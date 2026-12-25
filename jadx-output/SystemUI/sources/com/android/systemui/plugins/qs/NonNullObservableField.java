package com.android.systemui.plugins.qs;

import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NonNullObservableField<T> extends LocalObservableField<T> {
    public static final int $stable = 8;
    private final T defaultValue;

    public /* synthetic */ NonNullObservableField(Object obj, ObservableField[] observableFieldArr, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? new ObservableField[0] : observableFieldArr, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : function1);
    }

    @Override // com.android.systemui.plugins.qs.LocalObservableField, androidx.databinding.ObservableField
    public T get() {
        T t = (T) super.get();
        return t == null ? this.defaultValue : t;
    }

    public NonNullObservableField(T t, ObservableField<?>[] observableFieldArr) {
        this(t, observableFieldArr, false, null, 12, null);
    }

    public NonNullObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z) {
        this(t, observableFieldArr, z, null, 8, null);
    }

    public NonNullObservableField(T t) {
        this(t, null, false, null, 14, null);
    }

    public NonNullObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z, Function1 function1) {
        super(t, observableFieldArr, z, function1, null);
        this.defaultValue = t;
    }

    public /* synthetic */ NonNullObservableField(ObservableField[] observableFieldArr, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((ObservableField<?>[]) observableFieldArr, (i & 2) != 0 ? true : z, function1);
    }

    public NonNullObservableField(ObservableField<?>[] observableFieldArr, boolean z, Function1 function1) {
        this(function1.invoke(Boolean.TRUE), observableFieldArr, z, function1);
    }
}
