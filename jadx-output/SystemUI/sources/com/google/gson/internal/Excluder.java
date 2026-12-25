package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder DEFAULT = new Excluder();
    public List deserializationStrategies;
    public List serializationStrategies;
    public double version = -1.0d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.Excluder$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass1 extends TypeAdapter {
        public TypeAdapter delegate;
        public /* synthetic */ Excluder this$0;
        public /* synthetic */ Gson val$gson;
        public /* synthetic */ boolean val$skipDeserialize;
        public /* synthetic */ boolean val$skipSerialize;
        public /* synthetic */ TypeToken val$type;

        @Override // com.google.gson.TypeAdapter
        public final Object read(JsonReader jsonReader) throws IOException {
            if (this.val$skipDeserialize) {
                jsonReader.skipValue();
                return null;
            }
            TypeAdapter delegateAdapter = this.delegate;
            if (delegateAdapter == null) {
                delegateAdapter = this.val$gson.getDelegateAdapter(this.this$0, this.val$type);
                this.delegate = delegateAdapter;
            }
            return delegateAdapter.read(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
            if (this.val$skipSerialize) {
                jsonWriter.nullValue();
                return;
            }
            TypeAdapter delegateAdapter = this.delegate;
            if (delegateAdapter == null) {
                delegateAdapter = this.val$gson.getDelegateAdapter(this.this$0, this.val$type);
                this.delegate = delegateAdapter;
            }
            delegateAdapter.write(jsonWriter, obj);
        }
    }

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.serializationStrategies = list;
        this.deserializationStrategies = list;
    }

    public static boolean isAnonymousOrNonStaticLocal(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final Excluder m8968clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) {
        boolean z;
        boolean zExcludeClassChecks = excludeClassChecks(typeToken.getRawType());
        boolean z2 = false;
        if (zExcludeClassChecks) {
            z = true;
        } else {
            excludeClassInStrategy(true);
            z = false;
        }
        if (zExcludeClassChecks) {
            z2 = true;
        } else {
            excludeClassInStrategy(false);
        }
        if (!z && !z2) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$skipDeserialize = z2;
        anonymousClass1.val$skipSerialize = z;
        anonymousClass1.val$gson = gson;
        anonymousClass1.val$type = typeToken;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final boolean excludeClassChecks(Class cls) {
        if (this.version != -1.0d) {
            Since since = (Since) cls.getAnnotation(Since.class);
            Until until = (Until) cls.getAnnotation(Until.class);
            if (since != null) {
                if (this.version < since.value()) {
                    return true;
                }
            }
            if (until != null) {
                if (this.version >= until.value()) {
                    return true;
                }
            }
        }
        return isAnonymousOrNonStaticLocal(cls);
    }

    public final void excludeClassInStrategy(boolean z) {
        Iterator it = (z ? this.serializationStrategies : this.deserializationStrategies).iterator();
        while (it.hasNext()) {
            ((ExclusionStrategy) it.next()).getClass();
        }
    }
}
