package com.lowdragmc.lowdraglib.client.shader.management;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL43;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/** Minimal 1.20 Shader Storage Buffer bridge for Photon trail rendering. */
@Environment(EnvType.CLIENT)
public class ShaderSSBO {
    public final int id;
    private boolean invalid = false;
    private static final int BUFFER_TYPE = GL43.GL_SHADER_STORAGE_BUFFER;

    public ShaderSSBO() {
        this.id = GL43.glGenBuffers();
    }

    public void close() {
        if (!invalid) {
            GL30.glDeleteBuffers(id);
            invalid = true;
        }
    }

    public void bindBuffer() {
        if (!invalid) {
            GL30.glBindBuffer(BUFFER_TYPE, id);
        }
    }

    public void unBindBuffer() {
        GL30.glBindBuffer(BUFFER_TYPE, 0);
    }

    public void bindToShader(int programIndex, int storageBlockIndex, int index) {
        bindBuffer();
        GL43.glShaderStorageBlockBinding(programIndex, storageBlockIndex, index);
        unBindBuffer();
    }

    public void bindIndex(int index) {
        bindBuffer();
        GL43.glBindBufferBase(BUFFER_TYPE, index, id);
        unBindBuffer();
    }

    public void getSubData(long offset, float[] data) {
        bindBuffer();
        GL43.glGetBufferSubData(BUFFER_TYPE, offset, data);
        unBindBuffer();
    }

    public void createBufferData(long size, int mode) {
        bindBuffer();
        GL30.glBufferData(BUFFER_TYPE, size, mode);
        unBindBuffer();
    }

    public void createBufferData(FloatBuffer data, int mode) {
        bindBuffer();
        GL30.glBufferData(BUFFER_TYPE, data, mode);
        unBindBuffer();
    }

    public void bufferSubData(long offset, FloatBuffer data) {
        bindBuffer();
        GL30.glBufferSubData(BUFFER_TYPE, offset, data);
        unBindBuffer();
    }

    public void bufferSubData(long offset, ByteBuffer data) {
        bindBuffer();
        GL30.glBufferSubData(BUFFER_TYPE, offset, data);
        unBindBuffer();
    }

    public void bufferSubData(long offset, float[] data) {
        bindBuffer();
        GL30.glBufferSubData(BUFFER_TYPE, offset, data);
        unBindBuffer();
    }

    public void bufferSubData(long offset, int[] data) {
        bindBuffer();
        GL30.glBufferSubData(BUFFER_TYPE, offset, data);
        unBindBuffer();
    }
}
