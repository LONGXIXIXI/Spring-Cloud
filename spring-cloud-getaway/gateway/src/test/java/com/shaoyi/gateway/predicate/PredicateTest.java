package com.shaoyi.gateway.predicate;

import org.junit.Test;

import java.util.function.Predicate;

public class PredicateTest {
    @Test
    public void test1() {
        Predicate<String> predicate = new StringPredicate();
        System.out.println(predicate.test(""));
        System.out.println(predicate.test("hello"));
    }


    /*Predicate的其他写法*/

    /*
    * 匿名内部类
    * */

    @Test
    public void test2(){
        Predicate<String> predicate = new Predicate<String>(){
            @Override
            public boolean test(String s) {
                return s == null || s.isEmpty();
            }
        };
        System.out.println(predicate.test(""));
        System.out.println(predicate.test("hello"));
    }

    /*
    * lambda表达式
    * */

    @Test
    public void test3(){
        Predicate<String> predicate = s -> s == null || s.isEmpty();
        System.out.println(predicate.test(""));
        System.out.println(predicate.test("hello"));
    }

}
