package com.oplus.systemui.keyguard.anim.transition;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.android.keyguard.KeyguardViewController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ KeyguardViewController f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        KeyguardViewController keyguardViewController = this.f$1;
        try {
            KgdLogUtil.i("OplusGetOpenStartRectUtil", "start getOpenStartRectByContentProvider");
            Bundle bundleCall = context.getContentResolver().call(Uri.parse("content://com.oplus.gesture.actionbuttonkey.ActionRemoteStartContentProvider"), "onActionAnimationPosition", (String) null, (Bundle) null);
            if (bundleCall == null) {
                KgdLogUtil.i("OplusGetOpenStartRectUtil", "getOpenStartRectByContentProvider result is null");
                return new Rect();
            }
            int[] intArray = bundleCall.getIntArray("key_position");
            KgdLogUtil.i("OplusGetOpenStartRectUtil", "getOpenStartRectByContentProvider bundle:" + (intArray != null ? Arrays.toString(intArray) : null));
            return OplusGetOpenStartRectUtilKt.parseOpenStartRectByKeyPositionInSpruce(intArray, keyguardViewController);
        } catch (IllegalArgumentException e) {
            KgdLogUtil.e("OplusGetOpenStartRectUtil", "queryContentProvider IllegalArgumentException: " + e.getMessage());
            return new Rect();
        } catch (Exception e2) {
            KgdLogUtil.e("OplusGetOpenStartRectUtil", "queryContentProvider error: " + e2.getMessage());
            return new Rect();
        }
    }
}
