package com.android.systemui.shade.ui.composable;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.systemstatusicons.ui.compose.SystemStatusIconsLegacyKt;
import java.util.Map;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocalStatusIconContextKt$rememberStatusIconContext$1$1 implements StatusIconContext {
    public /* synthetic */ Context $context;
    public /* synthetic */ TintedIconManager.Factory $tintedIconManagerFactory;
    public Map iconContainerByContentKey;
    public Map iconManagerByContentKey;
    public Map movableContentByIconManager;

    @Override // com.android.systemui.shade.ui.composable.StatusIconContext
    public final StatusIconContainer iconContainer(ContentKey contentKey) {
        Map map = this.iconContainerByContentKey;
        Context context = this.$context;
        Object statusIconContainer = map.get(contentKey);
        if (statusIconContainer == null) {
            statusIconContainer = new StatusIconContainer(new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings_Header), null);
            map.put(contentKey, statusIconContainer);
        }
        return (StatusIconContainer) statusIconContainer;
    }

    @Override // com.android.systemui.shade.ui.composable.StatusIconContext
    public final TintedIconManager iconManager(ContentKey contentKey) {
        Map map = this.iconManagerByContentKey;
        TintedIconManager.Factory factory = this.$tintedIconManagerFactory;
        Object objCreate = map.get(contentKey);
        if (objCreate == null) {
            objCreate = factory.create(iconContainer(contentKey), StatusBarLocation.QS);
            map.put(contentKey, objCreate);
        }
        return (TintedIconManager) objCreate;
    }

    @Override // com.android.systemui.shade.ui.composable.StatusIconContext
    public final Function6 movableContent(TintedIconManager tintedIconManager) {
        Map map = this.movableContentByIconManager;
        Object objMovableSystemStatusIconsLegacyAndroidView = map.get(tintedIconManager);
        if (objMovableSystemStatusIconsLegacyAndroidView == null) {
            objMovableSystemStatusIconsLegacyAndroidView = SystemStatusIconsLegacyKt.movableSystemStatusIconsLegacyAndroidView(tintedIconManager);
            map.put(tintedIconManager, objMovableSystemStatusIconsLegacyAndroidView);
        }
        return (Function6) objMovableSystemStatusIconsLegacyAndroidView;
    }
}
