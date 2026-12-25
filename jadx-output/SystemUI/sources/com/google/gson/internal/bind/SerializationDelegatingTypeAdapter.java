package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SerializationDelegatingTypeAdapter<T> extends TypeAdapter {
    public abstract TypeAdapter getSerializationDelegate();
}
