package com.oplus.splitscreen;

import android.view.View;
import com.oplus.splitscreen.SplitControlBarMenu;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitControlBarMenu$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SplitControlBarMenu$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SplitControlBarMenu splitControlBarMenu = (SplitControlBarMenu) obj;
                splitControlBarMenu.hidePopupInMainThread();
                SplitControlBarMenu.SplitControlBarMenuHandler splitControlBarMenuHandler = splitControlBarMenu.mMenuHandler;
                if (splitControlBarMenuHandler != null) {
                    splitControlBarMenuHandler.onFullscreenClick(splitControlBarMenu.mShowForMainStage);
                    break;
                }
                break;
            default:
                SplitControlBarMenu.IconViewHolder iconViewHolder = (SplitControlBarMenu.IconViewHolder) obj;
                SplitControlBarMenu splitControlBarMenu2 = SplitControlBarMenu.this;
                splitControlBarMenu2.hidePopupInMainThread();
                SplitControlBarMenu.SplitControlBarMenuHandler splitControlBarMenuHandler2 = splitControlBarMenu2.mMenuHandler;
                if (splitControlBarMenuHandler2 != null) {
                    splitControlBarMenuHandler2.onAppIconClick(((SplitControlBarMenu.AppMenuItem) ((ArrayList) splitControlBarMenu2.mAppItems).get(iconViewHolder.getAdapterPosition())).mPkg, splitControlBarMenu2.mShowForMainStage);
                    break;
                }
                break;
        }
    }
}
