package com.oplus.systemui.subdisplay;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.ISubFullscreenCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SecondaryKeyguardProviderClient {
    public static final Companion Companion = new Companion();
    private static final String KEY_AOD_VISIBILITY_CHANGE_CALLBACK = "aodVisibilityCallback";
    private static final String KEY_AOD_VISIBILITY_TYPE = "aodVisibilityType";
    private static final String METHOD_ON_KEYGUARD_VIEW_DISMISS = "onKeyguardViewDismiss";
    private static final String METHOD_REQUEST_AOD_FULLSCREEN_VISIBILITY = "requestAodFullscreenVisibility";
    private static final String PROVIDER_URI = "com.oplus.secondaryhome.systemui.KeyguardProvider";
    private static final String TAG = "SecondaryKeyguardProviderClient";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void onKeyguardViewDismiss(Context context) {
        ContentResolver contentResolver;
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        try {
            contentResolver.call(PROVIDER_URI, METHOD_ON_KEYGUARD_VIEW_DISMISS, (String) null, new Bundle());
        } catch (IllegalArgumentException e) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("IllegalArgumentException: ", e.getMessage(), TAG);
        } catch (Exception e2) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("Exception: ", e2.getMessage(), TAG);
        }
    }

    public final void requestAodFullscreenVisibility(Context context, int i, ISubFullscreenCallback iSubFullscreenCallback) {
        ContentResolver contentResolver;
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, KEY_AOD_VISIBILITY_TYPE);
        bundleM.putBinder(KEY_AOD_VISIBILITY_CHANGE_CALLBACK, iSubFullscreenCallback.asBinder());
        try {
            contentResolver.call(PROVIDER_URI, METHOD_REQUEST_AOD_FULLSCREEN_VISIBILITY, (String) null, bundleM);
        } catch (IllegalArgumentException e) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("IllegalArgumentException: ", e.getMessage(), TAG);
        } catch (Exception e2) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("Exception: ", e2.getMessage(), TAG);
        }
    }
}
