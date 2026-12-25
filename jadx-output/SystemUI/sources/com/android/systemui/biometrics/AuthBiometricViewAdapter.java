package com.android.systemui.biometrics;

import android.os.Bundle;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AuthBiometricViewAdapter {
    View asView();

    void onAuthenticationFailed(int i, String str);

    void onError(int i, String str);

    void onHelp(int i, String str);

    void onSaveState(Bundle bundle);

    void restoreState(Bundle bundle);
}
