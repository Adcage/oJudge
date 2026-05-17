package com.oJudge.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestLombok {
    @Test
    public void test() {
        A a = new A();
        A build = A.builder()
                .id(1)
                .build();
    }
}
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
class A{
    private int id;
    private String name;
}