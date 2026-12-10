#version 110

uniform sampler2D bitmap;
uniform float brightness;
varying vec2 texCoord;

void main() {
    vec4 channel = texture2D(bitmap, texCoord);
    channel.rgb *= brightness;
    gl_FragColor = channel;
}

