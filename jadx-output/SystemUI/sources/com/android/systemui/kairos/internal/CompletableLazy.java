package com.android.systemui.kairos.internal;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.Lazy;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CompletableLazy implements Lazy {
    private Object _value;
    private final String name;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoValue {
        public static final NoValue INSTANCE = new NoValue();
    }

    public /* synthetic */ CompletableLazy(String str, int i) {
        this(NoValue.INSTANCE, (i & 2) != 0 ? null : str);
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj = this._value;
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("CompletableLazy(", this.name, ") accessed before initialized"));
        return null;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this._value != NoValue.INSTANCE;
    }

    public final void setValue(Object obj) {
        if (this._value == NoValue.INSTANCE) {
            this._value = obj;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("CompletableLazy value already set");
        }
    }

    public CompletableLazy(Object obj, String str) {
        this._value = obj;
        this.name = str;
    }
}
