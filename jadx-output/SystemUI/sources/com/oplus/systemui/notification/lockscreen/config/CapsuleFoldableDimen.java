package com.oplus.systemui.notification.lockscreen.config;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleFoldableDimen {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CapsuleFoldableDimen[] $VALUES;
    public static final Companion Companion;
    public static final CapsuleFoldableDimen ITEM_HEIGHT;
    public static final CapsuleFoldableDimen ITEM_WIDTH_MULTI;
    public static final CapsuleFoldableDimen ITEM_WIDTH_SINGLE;
    private static final String TAG = "CapsuleConfig";
    private static final Lazy mContext$delegate;
    private final int dimenId;
    private int realValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        private final Context getMContext() {
            return (Context) CapsuleFoldableDimen.mContext$delegate.getValue();
        }

        public final void loadFoldableDimens(Context context, String str) {
            Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, getMContext(), true, 4);
            contextUpdateDisplayConfiguration$default.getClass();
            for (CapsuleFoldableDimen capsuleFoldableDimen : CapsuleFoldableDimen.values()) {
                CapsuleFoldableDimen.access$loadDimen(capsuleFoldableDimen, contextUpdateDisplayConfiguration$default);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(capsuleFoldableDimen.getValue(), "CapsuleConfig-->", "SystemUi--Notification", ExifInterface$$ExternalSyntheticOutline1.m("loadFoldableDimens[loadReason:", str, "] ", capsuleFoldableDimen.name(), " - "));
                }
            }
        }
    }

    static {
        CapsuleFoldableDimen capsuleFoldableDimen = new CapsuleFoldableDimen("ITEM_WIDTH_SINGLE", 0, R.dimen.capsule_single_item_width);
        ITEM_WIDTH_SINGLE = capsuleFoldableDimen;
        CapsuleFoldableDimen capsuleFoldableDimen2 = new CapsuleFoldableDimen("ITEM_WIDTH_MULTI", 1, R.dimen.capsule_multi_item_width);
        ITEM_WIDTH_MULTI = capsuleFoldableDimen2;
        CapsuleFoldableDimen capsuleFoldableDimen3 = new CapsuleFoldableDimen("ITEM_HEIGHT", 2, R.dimen.capsule_item_height);
        ITEM_HEIGHT = capsuleFoldableDimen3;
        CapsuleFoldableDimen[] capsuleFoldableDimenArr = {capsuleFoldableDimen, capsuleFoldableDimen2, capsuleFoldableDimen3};
        $VALUES = capsuleFoldableDimenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(capsuleFoldableDimenArr);
        Companion = new Companion();
        mContext$delegate = LazyKt__LazyJVMKt.lazy(new CapsuleFoldableDimen$$ExternalSyntheticLambda0());
    }

    public CapsuleFoldableDimen(String str, int i, int i2) {
        this.dimenId = i2;
    }

    public static final void access$loadDimen(CapsuleFoldableDimen capsuleFoldableDimen, Context context) {
        Object objM10817constructorimpl;
        capsuleFoldableDimen.getClass();
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(context.getResources().getDimensionPixelSize(capsuleFoldableDimen.dimenId)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = 0;
        }
        capsuleFoldableDimen.realValue = ((Number) objM10817constructorimpl).intValue();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CapsuleFoldableDimen valueOf(String str) {
        return (CapsuleFoldableDimen) Enum.valueOf(CapsuleFoldableDimen.class, str);
    }

    public static CapsuleFoldableDimen[] values() {
        return (CapsuleFoldableDimen[]) $VALUES.clone();
    }

    public final int getDimenId() {
        return this.dimenId;
    }

    public final int getValue() {
        return this.realValue;
    }
}
