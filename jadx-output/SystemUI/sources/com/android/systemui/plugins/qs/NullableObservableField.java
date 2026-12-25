package com.android.systemui.plugins.qs;

import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NullableObservableField<T> extends LocalObservableField<T> {
    public static final int $stable = 8;

    public /* synthetic */ NullableObservableField(Object obj, ObservableField[] observableFieldArr, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? new ObservableField[0] : observableFieldArr, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : function1);
    }

    public NullableObservableField(T t) {
        this(t, null, false, null, 14, null);
    }

    public NullableObservableField(T t, ObservableField<?>[] observableFieldArr) {
        this(t, observableFieldArr, false, null, 12, null);
    }

    public NullableObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z) {
        this(t, observableFieldArr, z, null, 8, null);
    }

    public NullableObservableField() {
        this(null, null, false, null, 15, null);
    }

    public NullableObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z, Function1 function1) {
        super(t, observableFieldArr, z, function1, null);
    }

    public /* synthetic */ NullableObservableField(ObservableField[] observableFieldArr, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((ObservableField<?>[]) observableFieldArr, (i & 2) != 0 ? true : z, function1);
    }

    public NullableObservableField(ObservableField<?>[] observableFieldArr, boolean z, Function1 function1) {
        this(function1.invoke(Boolean.TRUE), observableFieldArr, z, function1);
    }
}
