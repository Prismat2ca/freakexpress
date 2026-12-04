#version 330

uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

layout(std140) uniform DesaturationConfig {
    float DesaturationPercentage;
};

void main() {
    vec4 color = texture(InSampler, texCoord);

    float gray = dot(color.rgb, vec3(0.299, 0.587, 0.114));

    vec3 finalColor = mix(color.rgb, vec3(gray), DesaturationPercentage);
    
    fragColor = vec4(finalColor, color.a);
}
