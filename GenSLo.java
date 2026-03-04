import org.objectweb.asm.*;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenSLo {
	public static void main(String[] args) throws Exception {
		ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);

		cw.visit(V1_8, ACC_PUBLIC + ACC_SUPER, "SLo", null, "java/lang/Object", null);

		MethodVisitor constructor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
		constructor.visitCode();
		constructor.visitVarInsn(ALOAD, 0);
		constructor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
		constructor.visitInsn(RETURN);
		constructor.visitMaxs(1, 1);
		constructor.visitEnd();

		MethodVisitor mv = cw.visitMethod(ACC_PUBLIC + ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
		mv.visitCode();

		mv.visitLdcInsn(100L);
		mv.visitLdcInsn(25L);
		mv.visitInsn(LSUB);
		mv.visitVarInsn(LSTORE, 1);

		mv.visitLdcInsn(10.5);
		mv.visitLdcInsn(3.5);
		mv.visitInsn(DSUB);
		mv.visitVarInsn(DSTORE, 3);

		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitVarInsn(LLOAD, 1);
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(J)V", false);

		mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		mv.visitVarInsn(DLOAD, 3);
		mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(D)V", false);

		mv.visitInsn(RETURN);
		mv.visitMaxs(4, 5);
		mv.visitEnd();

		cw.visitEnd();

		byte[] bytecode = cw.toByteArray();
		try (FileOutputStream fos = new FileOutputStream("SLo.class")) {
			fos.write(bytecode);
		}
		System.out.println("Generated SLo.class");
	}
}
