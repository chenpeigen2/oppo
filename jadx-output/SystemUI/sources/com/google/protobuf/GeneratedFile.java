package com.google.protobuf;

import com.google.protobuf.GeneratedMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GeneratedFile {
    public static void addOptionalExtension(ExtensionRegistry extensionRegistry, String str, String str2) {
        try {
            extensionRegistry.add((GeneratedMessage.GeneratedExtension<?, ?>) Class.forName(str).getField(str2).get(null));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
    }
}
