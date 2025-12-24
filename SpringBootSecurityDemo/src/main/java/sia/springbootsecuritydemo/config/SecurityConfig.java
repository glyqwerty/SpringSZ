package sia.springbootsecuritydemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;
import sia.springbootsecuritydemo.domain.User;
import sia.springbootsecuritydemo.repository.UserRepository;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
//为了使@PreAuthorize 工作，需要使用此注解
//@EnableGlobalMethodSecurity
public class SecurityConfig {
    /**
     * 创建用户喝登录验证用户身份时，使用的密码编码器
     * BCryptPasswordEncoder —— 应用 bcrypt 加强哈希加密
     * NoOpPasswordEncoder —— 不应用任何编码
     * Pbkdf2PasswordEncoder —— 应用 PBKDF2 加密
     * SCryptPasswordEncoder —— 应用 scrypt 哈希加密
     * StandardPasswordEncoder —— 应用 SHA-256 哈希加密
     * @return
     */
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    /**
     * 内存用户存储
     * @param passwordEncoder
     * @return
     */
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
//        List<UserDetails> userList=new ArrayList<>();
//        userList.add(new User("buzz",passwordEncoder.encode("password"), Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"))));
//        userList.add(new User("woddy",passwordEncoder.encode("password"), Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"))));
//        return new InMemoryUserDetailsManager(userList);
//    }


    /**
     * 数据库支持用户存储
     * @param
     * @return
     */
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository){
        return username -> {
            User user = userRepository.findByUsername(username);
            if(user!=null){ return user;}
            throw new UsernameNotFoundException("User '" + username + "' not found");
        };
    }

    /**
     * 在SecurityFilterChain配置安全规则
     * @param httpSecurity 充当生成器的角色，用户web级别安全配置
     * @return
     * @throws Exception
     *
     * access(String)如果 SpEL 表达式的值为 true，则允许访问
     * anonymous()默认用户允许访问
     * authenticated()认证用户允许访问
     * denyAll()无条件拒绝所有访问
     * fullyAuthenticated()如果用户是完全授权的（不是记住用户），则允许访问
     * hasAnyAuthority(String...)如果用户有任意给定的权限，则允许访问
     * hasAnyRole(String...)如果用户有任意给定的角色，则允许访问
     * hasAuthority(String)如果用户有给定的权限，则允许访问
     * hasIpAddress(String)来自给定 IP 地址的请求允许访问
     * hasRole(String)如果用户有给定的角色，则允许访问
     * not()拒绝任何其他访问方法
     * permitAll()无条件允许访问
     * rememberMe()允许认证了的同时标记了记住我的用户访问
     *
     *
     * Spring Security 对SpEL 的扩展Security
     *  authentication用户认证对象
     *  denyAll通常值为 false
     *  hasAnyAuthority(String… authorities)如果用户有任何一项授权，则为 true
     *  hasAnyRole(list of roles)如果用户有任何给定的角色，则为 true
     *  hasAuthority(String authority)如果用户有给定的授权，则为 true
     *  hasPermission(Object target, Object permission)如果用户有对给定目标的给定的授权，则为 true
     *  hasPermission(Object target, String targetType,
     *  Object permission)如果用户有对给定目标的给定的授权，则为 true
     *  hasRole(role)如果用户有给定的角色，则为 true
     *  hasIpAddress(IP Address)如果请求来自给定 IP 地址，则为 true
     *  isAnonymous()如果用户是默认用户，则为 true
     *  isAuthenticated()如果用户是认证了的，则为 true
     *  isFullyAuthenticated()如果用户被完全认证了的（不是使用记住我进行认证），则为 true
     *  isRememberMe()如果用户被标记为记住我后认证了，则为 true
     *  permitAll()通常值为 true
     *  principal用户 pricipal 对象
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
//        return httpSecurity.authorizeRequests().antMatchers("/design","/orders").hasRole("USER")
//                .antMatchers("/","/**").permitAll().and().build();
        // 使用SpringEL定义规则
//        return httpSecurity.authorizeRequests().antMatchers("/desgin","/orders").access("hasRole('USER')")
//                .antMatchers("/","/**").access("permitAll()").and().build();
        // 表达式会灵活很多，例如，只允ROLE_USER权限的用户在周二创建心的Taco
//        return httpSecurity.authorizeRequests().antMatchers("/design","/orders")
//                .access("hasRole('USER') &&  T(java.util.Calendar).getInstance().get(T(java.util.Calendar).DAY_OF_WEEK)==T(java.util.Calendar).TUESDAY")
//                .antMatchers("/","/**").access("permitAll()")
//                .and().build();

        //使用自定义权限表达式
        return httpSecurity
                .authorizeRequests().antMatchers("/design","/orders")
                .access("hasRole('User') and @dayOfWeekChecker.isTuesday()")
                .antMatchers("/login","/hello").permitAll()
                .anyRequest().authenticated()
//                .and()
                // 自定义登录表单
//                .formLogin()
                // 自定义登录页的路径，设置后需要控制器处理该路径上的请求
//                .loginPage("/login")
                //设置登录成功页面路径
//                .defaultSuccessUrl("/design")
                .and().build();
    }

    @Component("dayOfWeekChecker")
    public class DayOfWeekChecker{
        public boolean isTuesday(){
            return java.time.LocalDate.now().getDayOfWeek() == DayOfWeek.THURSDAY;
        }
    }


}
