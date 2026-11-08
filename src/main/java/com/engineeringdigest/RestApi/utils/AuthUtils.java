package com.engineeringdigest.RestApi.utils;

import com.engineeringdigest.RestApi.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Slf4j
public class AuthUtils {

  public static void AuthenticateUser(int id, String requiredLog) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User loggedInUser = (User) authentication.getPrincipal();
    if (loggedInUser.getId() != id && !loggedInUser.getRole().equals("ADMIN")) {
      log.warn(requiredLog, loggedInUser.getUsername(), id);
      throw new AccessDeniedException("Access denied");
    }
  }

  public static void isAdmin(String requiredLog, Object... logArguments) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User loggedInUser = (User) authentication.getPrincipal();
    if (!"ADMIN".equals(loggedInUser.getRole())) {
      Object[] arguments = new Object[logArguments.length + 1];
      arguments[0] = loggedInUser.getUsername();
      System.arraycopy(logArguments, 0, arguments, 1, logArguments.length);
      log.warn(requiredLog, arguments);
      throw new AccessDeniedException("Access denied");
    }
  }
}
