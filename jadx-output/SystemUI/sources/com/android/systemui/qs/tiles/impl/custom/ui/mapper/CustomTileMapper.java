package com.android.systemui.qs.tiles.impl.custom.ui.mapper;

import android.app.IUriGrantsManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileMapper implements QSTileDataToStateMapper {
    private final Context context;
    private final IUriGrantsManager uriGrantsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconResult {
        public final boolean failedToLoad;
        private final Icon icon;

        public IconResult(Icon icon, boolean z) {
            this.icon = icon;
            this.failedToLoad = z;
        }

        public final boolean getFailedToLoad() {
            return this.failedToLoad;
        }

        public final Icon getIcon() {
            return this.icon;
        }
    }

    public CustomTileMapper(Context context, IUriGrantsManager iUriGrantsManager) {
        this.context = context;
        this.uriGrantsManager = iUriGrantsManager;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, CustomTileDataModel customTileDataModel) {
        Context contextCreateContextAsUser;
        IconResult iconResult;
        Drawable drawableLoadDrawableCheckingUriGrant;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        boolean z = false;
        Icon.Loaded loaded = null;
        try {
            contextCreateContextAsUser = this.context.createContextAsUser(new UserHandle(customTileDataModel.getUser().getIdentifier()), 0);
        } catch (IllegalStateException unused) {
            contextCreateContextAsUser = null;
        }
        if (contextCreateContextAsUser != null) {
            android.graphics.drawable.Icon icon = customTileDataModel.getTile().getIcon();
            int callingAppUid = customTileDataModel.getCallingAppUid();
            String packageName = customTileDataModel.getComponentName().getPackageName();
            android.graphics.drawable.Icon defaultTileIcon = customTileDataModel.getDefaultTileIcon();
            if (icon != null) {
                try {
                    drawableLoadDrawableCheckingUriGrant = icon.loadDrawableCheckingUriGrant(contextCreateContextAsUser, this.uriGrantsManager, callingAppUid, packageName);
                } catch (Exception unused2) {
                    drawableLoadDrawableCheckingUriGrant = null;
                    z = true;
                }
            } else {
                drawableLoadDrawableCheckingUriGrant = null;
            }
            if (drawableLoadDrawableCheckingUriGrant == null) {
                drawableLoadDrawableCheckingUriGrant = defaultTileIcon != null ? defaultTileIcon.loadDrawable(contextCreateContextAsUser) : null;
            }
            if (drawableLoadDrawableCheckingUriGrant != null && (constantState = drawableLoadDrawableCheckingUriGrant.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
                loaded = new Icon.Loaded(drawableNewDrawable, (ContentDescription) null, (Integer) null, 12);
            }
            iconResult = new IconResult(loaded, z);
        } else {
            iconResult = new IconResult(null, true);
        }
        QSTileState.Companion companion = QSTileState.Companion;
        Icon icon2 = iconResult.getIcon();
        CharSequence label = customTileDataModel.getTile().getLabel();
        CustomTileMapper$$ExternalSyntheticLambda0 customTileMapper$$ExternalSyntheticLambda0 = new CustomTileMapper$$ExternalSyntheticLambda0();
        customTileMapper$$ExternalSyntheticLambda0.f$0 = customTileDataModel;
        customTileMapper$$ExternalSyntheticLambda0.f$1 = iconResult;
        VarHandle.storeStoreFence();
        return companion.build(icon2, label, customTileMapper$$ExternalSyntheticLambda0);
    }
}
