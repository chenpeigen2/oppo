package com.android.systemui.controls.management;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.management.ControlsModel;
import com.android.systemui.controls.ui.CanUseIconPredicate;
import com.android.systemui.controls.ui.RenderInfo;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlHolder extends Holder {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final ControlHolderAccessibilityDelegate accessibilityDelegate;
    private final CanUseIconPredicate canUseIconPredicate;
    private final CheckBox favorite;
    private final Function2 favoriteCallback;
    private final String favoriteStateDescription;
    private final ImageView icon;
    private final ControlsModel.MoveHelper moveHelper;
    private final String notFavoriteStateDescription;
    private final TextView removed;
    private final SafeIconLoader safeIconLoader;
    private final TextView subtitle;
    private final TextView title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlHolder$bindData$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ElementWrapper $wrapper;
        public /* synthetic */ ControlHolder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.updateFavorite(!r2.favorite.isChecked());
            this.this$0.getFavoriteCallback().invoke(((ControlInterface) this.$wrapper).getControlId(), Boolean.valueOf(this.this$0.favorite.isChecked()));
        }
    }

    public ControlHolder(View view, int i, ControlsModel.MoveHelper moveHelper, SafeIconLoader safeIconLoader, Function2 function2) {
        super(view);
        this.moveHelper = moveHelper;
        this.safeIconLoader = safeIconLoader;
        this.favoriteCallback = function2;
        this.favoriteStateDescription = this.itemView.getContext().getString(R.string.accessibility_control_favorite);
        this.notFavoriteStateDescription = this.itemView.getContext().getString(R.string.accessibility_control_not_favorite);
        this.icon = (ImageView) this.itemView.requireViewById(R.id.icon);
        this.title = (TextView) this.itemView.requireViewById(R.id.title);
        this.subtitle = (TextView) this.itemView.requireViewById(R.id.subtitle);
        this.removed = (TextView) this.itemView.requireViewById(R.id.status);
        CheckBox checkBox = (CheckBox) this.itemView.requireViewById(R.id.favorite);
        checkBox.setVisibility(0);
        this.favorite = checkBox;
        this.canUseIconPredicate = new CanUseIconPredicate(i);
        ControlHolderAccessibilityDelegate controlHolderAccessibilityDelegate = new ControlHolderAccessibilityDelegate(new ControlHolder$accessibilityDelegate$1(1, this, ControlHolder.class, "stateDescription", "stateDescription(Z)Ljava/lang/CharSequence;", 0), new ControlHolder$accessibilityDelegate$2(0, this, ControlHolder.class, "getLayoutPosition", "getLayoutPosition()I", 0), moveHelper);
        this.accessibilityDelegate = controlHolderAccessibilityDelegate;
        ViewCompat.setAccessibilityDelegate(this.itemView, controlHolderAccessibilityDelegate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.controls.management.Holder
    public void bindData(ElementWrapper elementWrapper) throws Resources.NotFoundException {
        ControlInterface controlInterface = (ControlInterface) elementWrapper;
        RenderInfo renderInfoLookup = RenderInfo.Companion.lookup(this.itemView.getContext(), controlInterface.getComponent(), controlInterface.getDeviceType(), 0);
        this.title.setText(controlInterface.getTitle());
        this.subtitle.setText(controlInterface.getSubtitle());
        updateFavorite(controlInterface.getFavorite());
        this.removed.setText(controlInterface.getRemoved() ? this.itemView.getContext().getText(R.string.controls_removed) : "");
        View view = this.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$wrapper = elementWrapper;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
        Context context = this.itemView.getContext();
        ColorStateList colorStateList = context.getResources().getColorStateList(renderInfoLookup.getForeground(), context.getTheme());
        this.icon.setImageTintList(null);
        Icon customIcon = controlInterface.getCustomIcon();
        if (customIcon != null) {
            CanUseIconPredicate canUseIconPredicate = this.canUseIconPredicate;
            canUseIconPredicate.getClass();
            Icon icon = canUseIconPredicate.invoke(customIcon).booleanValue() ? customIcon : null;
            if (icon != null) {
                Drawable drawableLoad = this.safeIconLoader.load(icon);
                this.icon.setImageDrawable(drawableLoad);
                if (drawableLoad != null) {
                    return;
                }
            }
        }
        this.icon.setImageDrawable(renderInfoLookup.getIcon());
        if (controlInterface.getDeviceType() != 52) {
            this.icon.setImageTintList(colorStateList);
        }
    }

    public final Function2 getFavoriteCallback() {
        return this.favoriteCallback;
    }

    public final ControlsModel.MoveHelper getMoveHelper() {
        return this.moveHelper;
    }

    public final SafeIconLoader getSafeIconLoader() {
        return this.safeIconLoader;
    }

    public final CharSequence stateDescription(boolean z) {
        if (!z) {
            return this.notFavoriteStateDescription;
        }
        if (this.moveHelper == null) {
            return this.favoriteStateDescription;
        }
        return this.itemView.getContext().getString(R.string.accessibility_control_favorite_position, Integer.valueOf(getLayoutPosition() + 1));
    }

    @Override // com.android.systemui.controls.management.Holder
    public final void updateFavorite(boolean z) {
        this.favorite.setChecked(z);
        this.accessibilityDelegate.setFavorite(z);
        this.itemView.setStateDescription(stateDescription(z));
    }
}
