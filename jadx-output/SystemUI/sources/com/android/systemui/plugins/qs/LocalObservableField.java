package com.android.systemui.plugins.qs;

import androidx.databinding.Observable;
import androidx.databinding.ObservableField;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LocalObservableField<T> extends ObservableField<T> {
    public static final int $stable = 8;
    private final LocalObservableField$dependencyObservableCallback$1 dependencyObservableCallback;
    private final HashMap<ObservableField<?>, Object> mDependencyValues;
    private final AtomicBoolean mIsAttached;
    private final AtomicReference<T> mValue;
    private final ObservableField<?>[] observableDependencies;
    private final Function1 onDependencyChanged;

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.plugins.qs.LocalObservableField$dependencyObservableCallback$1] */
    private LocalObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z, Function1 function1) {
        this.observableDependencies = observableFieldArr;
        this.onDependencyChanged = function1;
        this.mValue = new AtomicReference<>(t);
        this.mIsAttached = new AtomicBoolean(false);
        this.mDependencyValues = collectDependencyValue();
        this.dependencyObservableCallback = new Observable.OnPropertyChangedCallback(this) { // from class: com.android.systemui.plugins.qs.LocalObservableField$dependencyObservableCallback$1
            final /* synthetic */ LocalObservableField<Object> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i) {
                this.this$0.onDependencyChanged();
            }
        };
        if (z) {
            attach();
        }
    }

    private final HashMap<ObservableField<?>, Object> collectDependencyValue() {
        HashMap<ObservableField<?>, Object> map = new HashMap<>();
        for (ObservableField<?> observableField : this.observableDependencies) {
            map.put(observableField, observableField.get());
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onDependencyChanged() {
        Function1 function1 = this.onDependencyChanged;
        if (function1 != null) {
            set(function1.invoke(Boolean.FALSE));
        } else {
            notifyChange();
        }
    }

    private final boolean updateDependencyValue() {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        this.mDependencyValues.replaceAll(new BiFunction() { // from class: com.android.systemui.plugins.qs.LocalObservableField.updateDependencyValue.1
            @Override // java.util.function.BiFunction
            public final Object apply(ObservableField<?> observableField, Object obj) {
                Object obj2 = observableField.get();
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                ref$BooleanRef2.element = (!Intrinsics.areEqual(obj, obj2)) | ref$BooleanRef2.element;
                return obj2;
            }
        });
        return ref$BooleanRef.element;
    }

    public final synchronized void attach() {
        try {
            if (this.mIsAttached.compareAndSet(false, true)) {
                if (updateDependencyValue()) {
                    onDependencyChanged();
                }
                for (ObservableField<?> observableField : this.observableDependencies) {
                    observableField.addOnPropertyChangedCallback(this.dependencyObservableCallback);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void detach() {
        try {
            if (this.mIsAttached.compareAndSet(true, false)) {
                for (ObservableField<?> observableField : this.observableDependencies) {
                    observableField.removeOnPropertyChangedCallback(this.dependencyObservableCallback);
                }
                updateDependencyValue();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.databinding.ObservableField
    public T get() {
        return this.mValue.get();
    }

    @Override // androidx.databinding.ObservableField
    public void set(T t) {
        if (Intrinsics.areEqual(this.mValue.getAndSet(t), t)) {
            return;
        }
        notifyChange();
    }

    private LocalObservableField(T t) {
        this(t, null, false, null, 14, null);
    }

    public /* synthetic */ LocalObservableField(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    private LocalObservableField(T t, ObservableField<?>[] observableFieldArr) {
        this(t, observableFieldArr, false, null, 12, null);
    }

    public /* synthetic */ LocalObservableField(Object obj, ObservableField[] observableFieldArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (ObservableField<?>[]) observableFieldArr);
    }

    private LocalObservableField(T t, ObservableField<?>[] observableFieldArr, boolean z) {
        this(t, observableFieldArr, z, null, 8, null);
    }

    public /* synthetic */ LocalObservableField(Object obj, ObservableField[] observableFieldArr, boolean z, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (ObservableField<?>[]) observableFieldArr, z, function1);
    }

    public /* synthetic */ LocalObservableField(Object obj, ObservableField[] observableFieldArr, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (ObservableField<?>[]) observableFieldArr, z);
    }

    public /* synthetic */ LocalObservableField(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public /* synthetic */ LocalObservableField(Object obj, ObservableField[] observableFieldArr, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? new ObservableField[0] : observableFieldArr, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : function1, null);
    }

    private LocalObservableField() {
        this(null, null, false, null, 15, null);
    }
}
