package com.oplus.systemui.keyboardshortcuts;

import android.content.DialogInterface;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyboardShortcutsGuideExImpl$showDialog$1$1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyboardShortcutsGuideExImpl this$0;

    public /* synthetic */ KeyboardShortcutsGuideExImpl$showDialog$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dismissKeyboardShortcutsGuideForTablet();
                break;
            case 1:
                KeyboardShortcutsGuideExImpl.access$dismissAlertDialog(this.this$0);
                break;
            case 2:
                KeyboardShortcutsGuideExImpl.access$goToSetting(this.this$0);
                break;
            default:
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isExpRegion()) {
                    if (i == 0) {
                        this.this$0.selectKeyBoardMode = 0;
                    } else if (i == 1) {
                        this.this$0.selectKeyBoardMode = 1;
                    } else if (i == 2) {
                        this.this$0.selectKeyBoardMode = 2;
                    }
                } else if (i == 0) {
                    this.this$0.selectKeyBoardMode = 1;
                } else if (i == 1) {
                    this.this$0.selectKeyBoardMode = 2;
                }
                KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl = this.this$0;
                int i2 = keyboardShortcutsGuideExImpl.selectKeyBoardMode;
                int i3 = keyboardShortcutsGuideExImpl.keyboardShortModel;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("chick which:", i, i2, "  ,selectKeyBoardMode:", "  ,keyboardShortModel:");
                sbM.append(i3);
                LogUtil.i$default(LogUtil.TAG_KEYBOARD, "TabletKeyboardShortcutsGuideExImpl", sbM.toString(), null, 8);
                break;
        }
    }
}
