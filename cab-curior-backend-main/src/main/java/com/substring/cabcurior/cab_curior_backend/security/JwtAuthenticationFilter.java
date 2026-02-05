//package com.substring.cabcurior.cab_curior_backend.security;
//
//import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
//import io.jsonwebtoken.*;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import org.slf4j.LoggerFactory;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Collection;
//import java.util.List;
//import java.util.logging.Logger;
//
//@Component
//@RequiredArgsConstructor
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//    private  final JwtService jwtService;
//    private final UserRepository userRepository;
//    private Logger logger  = (Logger) LoggerFactory.getLogger(JwtAuthenticationFilter.class);
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        String header = request.getHeader("Authentication");
//
//        logger.info("Authentication header:{}",header);
//
//        if (header != null && header.startsWith("Bearer")){
//
//
//            String token = header.substring(7);
//            //check for access token
//
//
//            try{
//                if (!jwtService.isAccessToken(token)) {
//                    //message pass karte hai
//                    filterChain.doFilter(request, response);
//                    return;
//
//                }
//                Jws<Claims> parse = jwtService.parse(token);
//                Claims payload = parse.getBody();
//                String userId = payload.getSubject();
//               // Long uuId = User
//
//                userRepository.findById(Long.valueOf(userId)).ifPresent(user->{
//                    //check for user enable or not
//                    if (user.isEnable()) {
//                        //user mil chuka hai database se
//                        List<GrantedAuthority> authorities = user.getRoles() == null ? List.of() : user.getRoles().stream()
//                                .map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collection.toList());
//
//                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
//                                user.getEmail(),
//                                null,
//                                authorities
//                        );
//                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//
//                        // final line to set the authenticatin to security bcontext
//                        if (SecurityContextHolder.getContext().getAuthentication() == null)
//                            SecurityContextHolder.getContext().setAuthentication(authentication);
//                    }
//                });
//
//
//            } catch (ExpiredJwtException e){
//                e.printStackTrace();
//
//            }catch (MalformedJwtException e){
//                e.printStackTrace();
//
//            }catch (JwtException e){
//                e.printStackTrace();
//
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//        }
//    }
//}
