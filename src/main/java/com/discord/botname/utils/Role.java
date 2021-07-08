package com.discord.botname.utils;

import java.sql.ResultSet;

public class Role
{
    
  private final String name;
  private final Long role_id;
  private final int requiredEffect;
  
  public Role(ResultSet set) throws java.sql.SQLException {
    name = set.getString("name");
    role_id = set.getLong("role_id");
    requiredEffect = set.getInt("required_effect");
  }
  
  public String getName() {
    return name;
  }
  
  public Long getRole_id() {
    return role_id;
  }
  
  public int getRequiredEffect() {
    return requiredEffect;
  }
  
}
