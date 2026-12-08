package com.example.jwtauth.security;
import com.example.jwtauth.user.AppUserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import static org.springframework.security.core.authority.AuthorityUtils.createAuthorityList;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final AppUserRepository users;
 public CustomUserDetailsService(AppUserRepository users){this.users=users;}
 @Override public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
  var user=users.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
  return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),createAuthorityList("ROLE_"+user.getRole()));
 }
}
