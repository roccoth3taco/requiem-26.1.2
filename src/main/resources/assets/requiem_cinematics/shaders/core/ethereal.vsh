#version 330

// Match the vanilla GUI shader bindings without shader include callbacks.
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    mat4 TextureMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;

out vec2 uv;
flat out vec4 tint;
flat out vec2 scene;
flat out vec2 pointer;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    uv = step(vec2(1.5), UV0);
    pointer = UV0 - 2.0 * uv;
    tint = Color;
    scene = vec2(float(UV2.x) * 0.5, float(UV2.y) / 1024.0);
}
