/*
 *    Copyright 2009-2022 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.apache.ibatis.session;

import java.sql.Connection;

/**
 * Creates an {@link SqlSession} out of a connection or a DataSource
 *
 * @author Clinton Begin
 */
public interface SqlSessionFactory {

  // 创建默认的SqlSession对象
  SqlSession openSession();

  // 指定是否自动提交事务
  SqlSession openSession(boolean autoCommit);

  // 使用已有的数据库连接创建SqlSession对象
  SqlSession openSession(Connection connection);

  // 指定事务等级
  SqlSession openSession(TransactionIsolationLevel level);

  // 指定执行器类型
  SqlSession openSession(ExecutorType execType);

  // 组合执行器和自动提交
  SqlSession openSession(ExecutorType execType, boolean autoCommit);

  // 组合执行器和事务等级
  SqlSession openSession(ExecutorType execType, TransactionIsolationLevel level);

  // 组合执行器和连接
  SqlSession openSession(ExecutorType execType, Connection connection);

  // 获取Mybatis配置对象
  Configuration getConfiguration();

}
