package com.google.android.setupdesign.data;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.setupcompat.util.Logger;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetupProgressViewModelFactory implements ViewModelProvider.Factory {
    public static final Companion Companion = new Companion();
    private static final Logger logger = new Logger("SetupProgressViewModelFactory");
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SetupProgressViewModelFactory(Context context) {
        this.context = context;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
        if (cls.isAssignableFrom(SetupProgressViewModel.class)) {
            return new SetupProgressViewModel(this.context.getApplicationContext());
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown ViewModel class: ".concat(cls.getName()));
        return null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(SetupProgressViewModel.class)) {
            return new SetupProgressViewModel(this.context.getApplicationContext());
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown ViewModel class: ".concat(cls.getName()));
        return null;
    }
}
