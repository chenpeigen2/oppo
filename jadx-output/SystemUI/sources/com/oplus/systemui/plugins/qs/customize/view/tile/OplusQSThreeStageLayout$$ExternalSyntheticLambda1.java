package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.res.ColorStateList;
import android.util.Log;
import android.widget.ImageView;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSThreeStageLayout;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSThreeStageLayout$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ OplusQSThreeStageLayout f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OplusQSThreeStageLayout oplusQSThreeStageLayout = this.f$0;
        ImageView imageView = (ImageView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OplusQSThreeStageLayout.Companion companion = OplusQSThreeStageLayout.Companion;
        int activeIconColor = oplusQSThreeStageLayout.getActiveIconColor(zBooleanValue);
        ColorStateList imageTintList = imageView.getImageTintList();
        if (imageTintList == null || imageTintList.getDefaultColor() != activeIconColor) {
            imageView.setImageTintList(ColorStateList.valueOf(activeIconColor));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("handleAnimationEnd isSelected:", " tintColor:", Integer.toHexString(activeIconColor), zBooleanValue, " view:");
                sbM.append(imageView);
                sbM.append("]}");
                Log.d("SystemUi--QuickSettings", "OplusQSThreeStageLayout-->".concat(sbM.toString()));
            }
        }
        return Unit.INSTANCE;
    }
}
