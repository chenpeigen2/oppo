package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import java.lang.reflect.Type;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter {
    public final Gson context;
    public final TypeAdapter delegate;
    public final Type type;

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter typeAdapter, Type type) {
        this.context = gson;
        this.delegate = typeAdapter;
        this.type = type;
    }

    @Override // com.google.gson.TypeAdapter
    public final Object read(JsonReader jsonReader) {
        return this.delegate.read(jsonReader);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void write(com.google.gson.stream.JsonWriter r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.reflect.Type r0 = r3.type
            if (r5 == 0) goto L10
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 != 0) goto Lc
            boolean r1 = r0 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L10
        Lc:
            java.lang.Class r0 = r5.getClass()
        L10:
            java.lang.reflect.Type r1 = r3.type
            com.google.gson.TypeAdapter r2 = r3.delegate
            if (r0 == r1) goto L3d
            com.google.gson.reflect.TypeToken r1 = new com.google.gson.reflect.TypeToken
            r1.<init>(r0)
            com.google.gson.Gson r3 = r3.context
            com.google.gson.TypeAdapter r3 = r3.getAdapter(r1)
            boolean r0 = r3 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
            if (r0 != 0) goto L26
            goto L3c
        L26:
            r0 = r2
        L27:
            boolean r1 = r0 instanceof com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
            if (r1 == 0) goto L37
            r1 = r0
            com.google.gson.internal.bind.SerializationDelegatingTypeAdapter r1 = (com.google.gson.internal.bind.SerializationDelegatingTypeAdapter) r1
            com.google.gson.TypeAdapter r1 = r1.getSerializationDelegate()
            if (r1 != r0) goto L35
            goto L37
        L35:
            r0 = r1
            goto L27
        L37:
            boolean r0 = r0 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            r2 = r3
        L3d:
            r2.write(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.write(com.google.gson.stream.JsonWriter, java.lang.Object):void");
    }
}
