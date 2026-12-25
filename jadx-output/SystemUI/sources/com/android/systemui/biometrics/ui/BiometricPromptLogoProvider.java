package com.android.systemui.biometrics.ui;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.R;
import com.android.systemui.biometrics.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricPromptLogoProvider {
    private final ActivityTaskManager activityTaskManager;
    private final Context context;
    private final IconProvider iconProvider;
    private final PackageManager packageManager;

    public BiometricPromptLogoProvider(Context context, IconProvider iconProvider, ActivityTaskManager activityTaskManager, PackageManager packageManager) {
        this.context = context;
        this.iconProvider = iconProvider;
        this.activityTaskManager = activityTaskManager;
        this.packageManager = packageManager;
    }

    public final Drawable getLockIcon(int i) {
        return this.context.getResources().getDrawable(Utils.isManagedProfile(this.context, i) ? R.drawable.auth_dialog_enterprise : Utils.isSupervisingProfile(this.context, i) ? android.R.drawable.ic_clone_badge : R.drawable.auth_dialog_lock, this.context.getTheme());
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<android.graphics.drawable.Drawable, java.lang.String> getLogoInfo(com.android.systemui.biometrics.domain.model.BiometricPromptRequest r12) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.BiometricPromptLogoProvider.getLogoInfo(com.android.systemui.biometrics.domain.model.BiometricPromptRequest):kotlin.Pair");
    }
}
