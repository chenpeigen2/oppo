package com.android.systemui.util;

import java.lang.invoke.VarHandle;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ReferenceExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ReferenceExtKt$nullableAtomicReference$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements ReadWriteProperty {
        public AtomicReference t;

        public final AtomicReference<Object> getT() {
            return this.t;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public final Object getValue(Object obj, KProperty kProperty) {
            return this.t.get();
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object obj, KProperty kProperty, Object obj2) {
            this.t.set(obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ReferenceExtKt$softReference$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class C17271 implements ReadWriteProperty {
        public SoftReference softRef;

        public final SoftReference<Object> getSoftRef() {
            return this.softRef;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public final Object getValue(Object obj, KProperty kProperty) {
            return this.softRef.get();
        }

        public final void setSoftRef(SoftReference<Object> softReference) {
            this.softRef = softReference;
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object obj, KProperty kProperty, Object obj2) {
            this.softRef = new SoftReference(obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ReferenceExtKt$weakReference$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C17281 implements ReadWriteProperty {
        public WeakReference weakRef;

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public final Object getValue(Object obj, KProperty kProperty) {
            return this.weakRef.get();
        }

        public final WeakReference<Object> getWeakRef() {
            return this.weakRef;
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object obj, KProperty kProperty, Object obj2) {
            this.weakRef = new WeakReference(obj2);
        }

        public final void setWeakRef(WeakReference<Object> weakReference) {
            this.weakRef = weakReference;
        }
    }

    public static final <T> ReadWriteProperty nullableAtomicReference(T t) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.t = new AtomicReference(t);
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final <T> ReadWriteProperty softReference(T t) {
        C17271 c17271 = new C17271();
        c17271.softRef = new SoftReference(t);
        return c17271;
    }

    public static final <T> ReadWriteProperty weakReference(T t) {
        C17281 c17281 = new C17281();
        c17281.weakRef = new WeakReference(t);
        return c17281;
    }
}
