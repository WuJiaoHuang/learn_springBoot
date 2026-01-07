###添加依赖

    <!-- Maven -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <version>1.18.30</version>
        <scope>provided</scope>
    </dependency>
    
    <!-- Gradle -->
    dependencies {
    compileOnly 'org.projectlombok:lombok:1.18.30'
    annotationProcessor 'org.projectlombok:lombok:1.18.30'
    }


- 方式1：类级别（所有字段）

        @Getter
        @Setter
        public class User {
        private Long id;
        private String name;
        }

  - 方式2：字段级别（单个字段）
      
          public class User {
          @Getter
          @Setter
          private Long id;
        
              @Getter
              @Setter
              private String name;
          }


@ToString

@EqualsAndHashCode - 生成equals和hashCode

@Data   = @Getter + @Setter + @ToString + @EqualsAndHashCode
(注意:Data不会生成构造方法)

@NoArgsConstructor - 无参构造

@AllArgsConstructor - 全参构造



