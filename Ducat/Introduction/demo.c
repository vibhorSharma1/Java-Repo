#include <jni.h>
#include <stdio.h>
#include "MyNative.h"

JNIEXPORT void JNICALL Java_MyNative_sayHello(JNIEnv *env, jobject thisObj) {
    printf("Hello from native code!\n");
}
