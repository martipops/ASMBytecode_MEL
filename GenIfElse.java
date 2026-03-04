import org.objectweb.asm.*;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenIfElse {
	public static void main(String[] args) throws Exception {
		ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);

		cw.visit(V1_8, ACC_PUBLIC + ACC_SUPER, "IfElse", null, "java/lang/Object", null);

		MethodVisitor constructor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
		constructor.visitCode();
		constructor.visitVarInsn(ALOAD, 0);
		constructor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
		constructor.visitInsn(RETURN);
		constructor.visitMaxs(1, 1);
		constructor.visitEnd();

		MethodVisitor mv = cw.visitMethod(ACC_PUBLIC + ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
		mv.visitCode();

		mv.visitLdcInsn(15);
		mv.visitVarInsn(ISTORE, 1);

		Label elseLabel = new Label();
		Label endLabel = new Label();

		mv.visitVarInsn(ILOAD, 1);
		mv.visitLdcInsn(10);
		mv.visitJumpInsn(IF_ICMPLE, elseLabel);

		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitLdcInsn("Greater than 10");
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(Ljava/lang/String;)V", false);
		mv.visitJumpInsn(GOTO, endLabel);

		mv.visitLabel(elseLabel);
		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitLdcInsn("Less than or equal to 10");
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(Ljava/lang/String;)V", false);

		mv.visitLabel(endLabel);
		mv.visitInsn(RETURN);
		mv.visitMaxs(2, 2);
		mv.visitEnd();

		cw.visitEnd();

		byte[] bytecode = cw.toByteArray();
		try (FileOutputStream fos = new FileOutputStream("IfElse.class")) {
			fos.write(bytecode);
		}
		System.out.println("Generated IfElse.class");
	}
}
