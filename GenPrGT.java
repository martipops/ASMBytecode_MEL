import org.objectweb.asm.*;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenPrGT {
	public static void main(String[] args) throws Exception {
		ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);

		cw.visit(V1_8, ACC_PUBLIC + ACC_SUPER, "PrGT", null, "java/lang/Object", null);

		MethodVisitor constructor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
		constructor.visitCode();
		constructor.visitVarInsn(ALOAD, 0);
		constructor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
		constructor.visitInsn(RETURN);
		constructor.visitMaxs(1, 1);
		constructor.visitEnd();

		MethodVisitor mv = cw.visitMethod(ACC_PUBLIC + ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
		mv.visitCode();

		int num1 = 7;
		int num2 = 12;

		mv.visitLdcInsn(num1);
		mv.visitVarInsn(ISTORE, 1);

		mv.visitLdcInsn(num2);
		mv.visitVarInsn(ISTORE, 2);

		Label printSecond = new Label();
		Label end = new Label();

		mv.visitVarInsn(ILOAD, 1);
		mv.visitVarInsn(ILOAD, 2);
		mv.visitJumpInsn(IF_ICMPLE, printSecond);

		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitVarInsn(ILOAD, 1);
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(I)V", false);
		mv.visitJumpInsn(GOTO, end);

		mv.visitLabel(printSecond);
		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitVarInsn(ILOAD, 2);
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(I)V", false);

		mv.visitLabel(end);
		mv.visitInsn(RETURN);
		mv.visitMaxs(3, 3);
		mv.visitEnd();

		cw.visitEnd();

		byte[] bytecode = cw.toByteArray();
		try (FileOutputStream fos = new FileOutputStream("PrGT.class")) {
			fos.write(bytecode);
		}
		System.out.println("Generated PrGT.class");
	}
}
