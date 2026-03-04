import java.io.FileOutputStream;

import org.objectweb.asm.*;

import static org.objectweb.asm.Opcodes.*;

public class GenDFlo {
    public static void main(String[] args) throws Exception {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);

        cw.visit(V1_8, ACC_PUBLIC + ACC_SUPER, "DFlo", null, "java/lang/Object", null);

        MethodVisitor constructor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
        constructor.visitCode();
        constructor.visitVarInsn(ALOAD, 0);
        constructor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        constructor.visitInsn(RETURN);
        constructor.visitMaxs(1, 1);
        constructor.visitEnd();

        MethodVisitor mv = cw.visitMethod(ACC_PUBLIC + ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
        mv.visitCode();


        mv.visitLdcInsn(15.0f);
        mv.visitLdcInsn(3.0f);
        mv.visitInsn(FDIV);
        mv.visitVarInsn(FSTORE, 1);


        mv.visitLdcInsn(20.0);
        mv.visitLdcInsn(4.0);
        mv.visitInsn(DDIV);
        mv.visitVarInsn(DSTORE, 2);


        mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(FLOAD, 1);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(F)V", false);


        mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(DLOAD, 2);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(D)V", false);

        mv.visitInsn(RETURN);
        mv.visitMaxs(4, 5);
        mv.visitEnd();

        cw.visitEnd();


        byte[] bytecode = cw.toByteArray();
        try (FileOutputStream fos = new FileOutputStream("DFlo.class")) {
            fos.write(bytecode);
        }
        System.out.println("Generated DFlo.class");
    }
}
