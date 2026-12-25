package com.android.systemui.user.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.common.ui.binder.TextViewBinder;
import com.android.systemui.user.ui.viewmodel.UserViewModel;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserViewBinder {
    public static final UserViewBinder INSTANCE = new UserViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.ui.binder.UserViewBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ UserViewModel $viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewModel.getOnClicked().invoke();
        }
    }

    public final void bind(View view, UserViewModel userViewModel) throws Resources.NotFoundException {
        TextViewBinder.INSTANCE.bind((TextView) view.requireViewById(R.id.user_switcher_text), userViewModel.getName());
        ImageView imageView = (ImageView) view.requireViewById(R.id.user_switcher_icon);
        Context context = view.getContext();
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        Drawable drawable = resources.getDrawable(R.drawable.user_switcher_icon_large, theme);
        if (drawable == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable.mutate();
        if (userViewModel.isSelectionMarkerVisible) {
            ((GradientDrawable) layerDrawable.findDrawableByLayerId(R.id.ring)).setStroke(context.getResources().getDimensionPixelSize(R.dimen.user_switcher_icon_selected_width), Utils.getColorAttrDefaultColor(android.R.^attr-private.clickColor, 0, context));
        }
        layerDrawable.setDrawableByLayerId(R.id.user_avatar, userViewModel.getImage());
        imageView.setImageDrawable(layerDrawable);
        view.setAlpha(userViewModel.getAlpha());
        if (userViewModel.getOnClicked() == null) {
            view.setOnClickListener(null);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$viewModel = userViewModel;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
    }
}
