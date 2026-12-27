package android.opengl;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;
import org.lwjgl.system.MemoryUtil;

import java.nio.*;
import java.nio.charset.StandardCharsets;

public class GLES20 {
    private static long addr(Buffer b) {
        if (b == null) return 0L;
        if (b instanceof ByteBuffer) return MemoryUtil.memAddress((ByteBuffer)b);
        if (b instanceof ShortBuffer) return MemoryUtil.memAddress((ShortBuffer)b);
        if (b instanceof IntBuffer) return MemoryUtil.memAddress((IntBuffer)b);
        if (b instanceof FloatBuffer) return MemoryUtil.memAddress((FloatBuffer)b);
        throw new IllegalArgumentException(b.getClass().getName());
    }

    public static void glAttachShader(int p, int s) { GL20.glAttachShader(p, s); }
    public static void glBindBuffer(int t, int b) { GL15.glBindBuffer(t, b); }
    public static void glBindTexture(int t, int x) { GL11.glBindTexture(t, x); }
    public static void glBlendFuncSeparate(int a, int b, int c, int d) { GL14.glBlendFuncSeparate(a, b, c, d); }
    public static void glBufferData(int t, int size, Buffer data, int usage) { GL15.nglBufferData(t, size, addr(data), usage); }
    public static void glBufferSubData(int t, int off, int size, Buffer data) { GL15.nglBufferSubData(t, off, size, addr(data)); }
    public static void glClear(int m) { GL11.glClear(m); }
    public static void glClearColor(float r, float g, float b, float a) { GL11.glClearColor(r, g, b, a); }
    public static void glCompileShader(int s) { GL20.glCompileShader(s); }
    public static int glCreateProgram() { return GL20.glCreateProgram(); }
    public static int glCreateShader(int type) { return GL20.glCreateShader(type); }
    public static void glDeleteProgram(int p) { GL20.glDeleteProgram(p); }
    public static void glDeleteShader(int s) { GL20.glDeleteShader(s); }
    public static void glDepthMask(boolean f) { GL11.glDepthMask(f); }
    public static void glDisable(int c) { GL11.glDisable(c); }
    public static void glEnable(int c) { GL11.glEnable(c); }
    public static void glDisableVertexAttribArray(int i) { GL20.glDisableVertexAttribArray(i); }
    public static void glEnableVertexAttribArray(int i) { GL20.glEnableVertexAttribArray(i); }
    public static void glDrawArrays(int m, int first, int count) { GL11.glDrawArrays(m, first, count); }
    public static void glDrawElements(int m, int count, int type, int offset) { GL11.glDrawElements(m, count, type, (long)offset);}
    public static void glDrawElements(int m, int count, int type, Buffer indices) { GL11.nglDrawElements(m, count, type, addr(indices)); }
    public static void glFinish() { GL11.glFinish(); }
    public static void glGenerateMipmap(int t) { GL30.glGenerateMipmap(t); }
    public static int glGetError() { return GL11.glGetError();}
    public static void glGetFloatv(int n, FloatBuffer out) { GL11.glGetFloatv(n, out);}
    public static void glGetIntegerv(int n, IntBuffer out) { GL11.glGetIntegerv(n, out);}
    public static int glGetAttribLocation(int p, String name) { return GL20.glGetAttribLocation(p, name); }
    public static int glGetUniformLocation(int p, String name) { return GL20.glGetUniformLocation(p, name); }
    public static String glGetProgramInfoLog(int p) { return GL20.glGetProgramInfoLog(p); }
    public static String glGetShaderInfoLog(int s) { return GL20.glGetShaderInfoLog(s); }
    public static void glGetProgramiv(int p, int n, IntBuffer out) { GL20.glGetProgramiv(p, n, out);}
    public static void glGetProgramiv(int p, int n, int[] out, int off) { out[off] = GL20.glGetProgrami(p, n);}
    public static void glGetShaderiv(int s, int n, IntBuffer out) { GL20.glGetShaderiv(s, n, out); }
    public static void glGetShaderiv(int s, int n, int[] out, int off) { out[off] = GL20.glGetShaderi(s, n); }
    public static void glLinkProgram(int p) { GL20.glLinkProgram(p); }
    public static void glValidateProgram(int p) { GL20.glValidateProgram(p); }
    public static void glUseProgram(int p) { GL20.glUseProgram(p); }
    public static void glPixelStorei(int n, int v) { GL11.glPixelStorei(n, v); }
    public static void glScissor(int x, int y, int w, int h) { GL11.glScissor(x, y, w, h); }
    public static void glViewport(int x, int y, int w, int h) { GL11.glViewport(x, y, w, h); }
    public static void glTexParameterf(int t, int n, float v) { GL11.glTexParameterf(t, n, v); }
    public static void glTexParameteri(int t, int n, int v) { GL11.glTexParameteri(t, n, v);}
    public static void glUniform1f(int l, float v) { GL20.glUniform1f(l, v); }
    public static void glUniform1i(int l, int v) { GL20.glUniform1i(l, v); }

    public static void glTexImage2D(int t, int level, int internal, int w, int h, int border, int format, int type, Buffer px) {
        GL11.nglTexImage2D(t, level, internal, w, h, border, format, type, addr(px));
    }

    public static void glCompressedTexImage2D(int t, int level, int internal, int w, int h, int border, int size, Buffer data) {
        GL13.nglCompressedTexImage2D(t, level, internal, w, h, border, size, addr(data));
    }

    public static void glVertexAttribPointer(int i, int size, int type, boolean norm, int stride, int offset) {
        GL20.glVertexAttribPointer(i, size, type, norm, stride, (long)offset);
    }

    public static void glVertexAttribPointer(int i, int size, int type, boolean norm, int stride, Buffer data) {
        GL20.nglVertexAttribPointer(i, size, type, norm, stride, addr(data));
    }

    public static void glGenTextures(int n, int[] ids, int off) {
        for (int i = 0; i < n; i++) ids[off + i] = GL11.glGenTextures();
    }

    public static void glDeleteTextures(int n, int[] ids, int off) {
        for (int i = 0; i < n; i++) GL11.glDeleteTextures(ids[off + i]);
    }

    public static void glGenBuffers(int n, int[] ids, int off) {
        for (int i = 0; i < n; i++) ids[off + i] = GL15.glGenBuffers();
    }

    public static void glDeleteBuffers(int n, int[] ids, int off) {
        for (int i = 0; i < n; i++) GL15.glDeleteBuffers(ids[off + i]);
    }

    public static void glUniformMatrix3fv(int l, int count, boolean transpose, float[] v, int off) {
        FloatBuffer f = BufferUtils.createFloatBuffer(count * 9);
        f.put(v, off, count * 9).flip();
        GL20.glUniformMatrix3fv(l, transpose, f);
    }

    public static void glUniformMatrix4fv(int l, int count, boolean transpose, float[] v, int off) {
        FloatBuffer f = BufferUtils.createFloatBuffer(count * 16);
        f.put(v, off, count * 16).flip();
        GL20.glUniformMatrix4fv(l, transpose, f);
    }

    public static void glGetActiveAttrib(int p, int index, int bufSize, int[] length, int lo, int[] size, int so, int[] type, int to, byte[] name, int no) {
        IntBuffer s = BufferUtils.createIntBuffer(1), t = BufferUtils.createIntBuffer(1);
        copyName(GL20.glGetActiveAttrib(p, index, bufSize, s, t), length, lo, name, no);
        size[so] = s.get(0);
        type[to] = t.get(0);
    }

    public static void glGetActiveUniform(int p, int index, int bufSize, int[] length, int lo, int[] size, int so, int[] type, int to, byte[] name, int no) {
        IntBuffer s = BufferUtils.createIntBuffer(1), t = BufferUtils.createIntBuffer(1);
        copyName(GL20.glGetActiveUniform(p, index, bufSize, s, t), length, lo, name, no);
        size[so] = s.get(0);
        type[to] = t.get(0);
    }

    private static void copyName(String n, int[] length, int lo, byte[] out, int off) {
        byte[] b = n.getBytes(StandardCharsets.US_ASCII);
        int len = Math.min(b.length, out.length - off - 1);
        System.arraycopy(b, 0, out, off, len);
        out[off + len] = 0;
        length[lo] = len;
    }

    public static void glShaderSource(int shader, String src) {
        // GLSL ES -> desktop GLSL 1.20
        if (!src.startsWith("#version")) {
            src = "#version 120\n#define lowp\n#define mediump\n#define highp\n"
                    + src.replaceAll("(?m)^[ \\t]*precision\\s+\\w+\\s+\\w+\\s*;", "");
        }
        GL20.glShaderSource(shader, src);
    }

    public static String glGetString(int name) {
        String s = GL11.glGetString(name);
        // no ASTC so it picks PNG which a PC GPU can use
        if (name == GL11.GL_EXTENSIONS && s != null) s = s.replace("_texture_compression_astc", "_no_astc");
        return s == null ? "" : s;
    }
}
