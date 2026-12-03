// 一个类没有显示继承任何类时，默认继承java.lang.Object类。

import java.io.PrintStream;

public class ObjectTest {
    public static void main(String[] args) {
        ObjectTest obj = new ObjectTest();

        System.out.println(obj.toString());  // 有 null 指针的风险
        //  ObjectTest@6acbcfc0  对象的内存地址

        System.out.println(obj);   // 没有，很安全，会打印 ‘null’
        //  ObjectTest@6acbcfc0  对象的内存地址

//        因为：

//        public void println(Object x) {
//            String s = String.valueOf(x);
//            if (getClass() == PrintStream.class) {
//                // need to apply String.valueOf again since first invocation
//                // might return null
//                writeln(String.valueOf(s));
//            } else {
//                synchronized (this) {
//                    print(s);
//                    newLine();
//                }
//            }
//        }
//        public static String valueOf(Object obj) {
//            return (obj == null) ? "null" : obj.toString();
//        }

    }
}

///**
// * Class {@code Object} is the root of the class hierarchy.
// * Every class has {@code Object} as a superclass. All objects,
// * including arrays, implement the methods of this class.
// *
// * @see     java.lang.Class
// * @since   1.0
// */
//       public class Object { }
//
