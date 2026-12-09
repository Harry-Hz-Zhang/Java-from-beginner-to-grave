/**
 * 无效名字异常（这些异常都是和业务挂钩的，JDK中没有，需要我们自定义。）
 * 在Java语言当中，异常如何自定义，请背会：
 *      第一步：编写一个异常类继承 Exception/RuntimeException
 *      第二步：编写两个构造方法，一个无参，一个带String参数的。
 *
 * 如果异常类继承的是：Exception，那么这个异常就是编译时异常。
 * 如果异常类继承的是：RuntimeException，那么这个异常就是运行时异常。
 */
public class IllegalNameException extends Exception{
    public IllegalNameException() { }
    public IllegalNameException(String msg){
        super(msg);
    }
}

/*
什么情况下把程序定义为「编译时异常」？
    外部的异常，例如「磁盘坏了」「某个文件不存在」
    发生的概率较高

    所以类似于「名字不合法」这种业务问题，应该设定为编译时异常

什么情况下把程序定义为「运行时异常」？
    程序本身的问题，例如「空指针」
 */