package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class CompatUIStatusManager {
    public static final int COMPAT_UI_EDUCATION_HIDDEN = 0;
    private static final int COMPAT_UI_EDUCATION_UNDEFINED = -1;
    public static final int COMPAT_UI_EDUCATION_VISIBLE = 1;
    private int mCurrentValue;

    @NonNull
    private final IntSupplier mReader;

    @NonNull
    private final IntConsumer mWriter;

    public CompatUIStatusManager() {
        this(new CompatUIStatusManager$$ExternalSyntheticLambda0(), new CompatUIStatusManager$$ExternalSyntheticLambda1());
    }

    private int getCurrentValue() {
        if (this.mCurrentValue == -1) {
            this.mCurrentValue = this.mReader.getAsInt();
        }
        return this.mCurrentValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$1() {
        return 0;
    }

    public boolean isEducationVisible() {
        return getCurrentValue() == 1;
    }

    public void onEducationHidden() {
        if (this.mCurrentValue != 0) {
            this.mCurrentValue = 0;
            this.mWriter.accept(0);
        }
    }

    public void onEducationShown() {
        if (this.mCurrentValue != 1) {
            this.mCurrentValue = 1;
            this.mWriter.accept(1);
        }
    }

    public CompatUIStatusManager(@NonNull IntConsumer intConsumer, @NonNull IntSupplier intSupplier) {
        this.mCurrentValue = -1;
        this.mWriter = intConsumer;
        this.mReader = intSupplier;
    }
}
