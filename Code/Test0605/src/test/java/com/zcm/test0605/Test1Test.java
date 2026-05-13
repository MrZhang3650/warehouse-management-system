package com.zcm.test0605;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

public class Test1Test {
    /**
     * 1.测试方法上必须使用@Test注解
     * 2.测试方法必须使用public void修饰
     * 3.尽量不在业务区域写测试类，
     * 4.测试类种所在的包名应该和需要测试的类一样
     * 5.测试单元中的每个方法必须可以单独测试，方法之间不能有依赖
     * 6.测试类使用Test作为类名后缀（非强制）
     * 7.测试方法使用Test作为方法名后缀
     */
    /**
     * void assertEquals(Object object,Object object)   判断输入的参数值是否相等
     * void assertFalse(boolean condition)  判断输入参数是否为false
     * void assertTrue(boolean condition)   判断输入参数是否为true
     * void assertNotNull(Object object)    判断输入参数是否不为null
     * void assertNull(Object object)判断输入参数是否为null
     * void assertSame(Object object,Object object)判断引用对象是否相等（必须传入引用类型）
     * void assertNotSame(Object object,Object object)判断引用对象是否不相等
     * assertEquals(double expected, double actual, double delta)检查指定精度的double值是否相等（delta为可以波动的范围）
     */

    Test1 test1 = new Test1();

    @Test
    public void addTest() {
        int add = test1.add(1,2);
        Assert.assertEquals("错误",3,add);
    }

    @Test
    public void subTest() {
        int sub = test1.sub(1,2);
        Assert.assertEquals("错误",-1,sub);
    }

    @Test(timeout = 1000)
    public void mulTest() throws InterruptedException {
        //让线程终止1000毫秒
        Thread.sleep(1007);
        int mul = test1.mul(1,2);
        Assert.assertEquals("错误",2,mul);
    }

    //验证忽略
    @Ignore
    @Test(expected = ArithmeticException.class)
    public void divTest() {
        int div = test1.div(1,2);
        Assert.assertEquals("错误",0,div);
    }
}