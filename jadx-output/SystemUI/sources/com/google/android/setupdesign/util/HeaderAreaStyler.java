package com.google.android.setupdesign.util;

import android.content.Context;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class HeaderAreaStyler {
    static final String WARN_TO_USE_DRAWABLE = "To achieve scaling icon in SetupDesign lib, should use vector drawable icon from ";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.util.HeaderAreaStyler$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ ImageView val$imageView;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.val$imageView.getViewTreeObserver().removeOnPreDrawListener(this);
            if (this.val$imageView.getDrawable() == null || (this.val$imageView.getDrawable() instanceof VectorDrawable) || (this.val$imageView.getDrawable() instanceof VectorDrawableCompat)) {
                return true;
            }
            String str = Build.TYPE;
            if (!str.equals("userdebug") && !str.equals("eng")) {
                return true;
            }
            Log.w("HeaderAreaStyler", HeaderAreaStyler.WARN_TO_USE_DRAWABLE + this.val$imageView.getContext().getPackageName());
            return true;
        }
    }

    public static int getPartnerConfigDimension(Context context, PartnerConfig partnerConfig, int i) {
        return PartnerConfigHelper.get(context).isPartnerConfigAvailable(partnerConfig) ? (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f) : i;
    }
}
