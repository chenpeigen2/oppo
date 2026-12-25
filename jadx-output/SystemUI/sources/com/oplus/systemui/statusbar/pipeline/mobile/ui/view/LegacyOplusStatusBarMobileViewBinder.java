package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.oplus.systemui.statusbar.phone.signal.widget.OplusModernStatusBarMobileView;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModel;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModel;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LegacyOplusStatusBarMobileViewBinder extends AbstractOplusStatusBarMobileViewBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LegacyOplusStatusBarMobileViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Os16Binding extends AbstractOplusStatusBarMobileViewBinder.Binding {
        private final ImageView mobileRoaming;
        private final ImageView mobileType;

        public Os16Binding(LegacyOplusStatusBarMobileViewBinder legacyOplusStatusBarMobileViewBinder, ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel) {
            super(legacyOplusStatusBarMobileViewBinder, viewGroup, locationBasedMobileViewModel, oplusMobileIconViewModel);
            this.mobileType = (ImageView) viewGroup.findViewById(R.id.mobile_type);
            this.mobileRoaming = (ImageView) viewGroup.findViewById(R.id.mobile_roaming);
        }

        public final void bindNetworkTypeIcon(Icon.Resource resource) {
            ImageView imageView = this.mobileType;
            if (imageView != null) {
                if (resource == null) {
                    imageView.setVisibility(8);
                } else {
                    IconViewBinder.INSTANCE.bind(resource, imageView);
                    imageView.setVisibility(0);
                }
            }
        }

        public final void bindRoamingIcon(int i) {
            if (i <= 0) {
                ImageView imageView = this.mobileRoaming;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                Space roamingSpace = getRoamingSpace();
                if (roamingSpace != null) {
                    roamingSpace.setVisibility(8);
                    return;
                }
                return;
            }
            Space roamingSpace2 = getRoamingSpace();
            if (roamingSpace2 != null) {
                roamingSpace2.setVisibility(0);
            }
            ImageView imageView2 = this.mobileRoaming;
            if (imageView2 != null) {
                imageView2.setImageResource(i);
                imageView2.setVisibility(0);
            }
        }

        @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder.Binding
        public void bindSubclassFlows(CoroutineScope coroutineScope) {
            BuildersKt.launch$default(coroutineScope, null, null, new LegacyOplusStatusBarMobileViewBinder$Os16Binding$bindSubclassFlows$1(this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new LegacyOplusStatusBarMobileViewBinder$Os16Binding$bindSubclassFlows$2(this, null), 3);
        }

        @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder.Binding
        public final void initViews(int i) throws Resources.NotFoundException {
            super.initViews(i);
            bindNetworkTypeIcon((Icon.Resource) getOplusViewModel().getNetworkTypeIcon().getValue());
            bindRoamingIcon(((Number) getOplusViewModel().getRoamId().getValue()).intValue());
        }

        @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder.Binding
        public final void updateTint(int i) {
            super.updateTint(i);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
            ImageView imageView = this.mobileType;
            if (imageView != null) {
                imageView.setImageTintList(colorStateListValueOf);
            }
            ImageView imageView2 = this.mobileRoaming;
            if (imageView2 != null) {
                imageView2.setImageTintList(colorStateListValueOf);
            }
        }
    }

    public LegacyOplusStatusBarMobileViewBinder(Context context, OplusMobileIconsViewModel oplusMobileIconsViewModel) {
        super(context, oplusMobileIconsViewModel);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder
    public AbstractOplusStatusBarMobileViewBinder.Binding createBinding(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel) {
        return new Os16Binding(this, viewGroup, locationBasedMobileViewModel, oplusMobileIconViewModel);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder, com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder
    public OplusModernStatusBarMobileView fromContext(Context context) {
        return (OplusModernStatusBarMobileView) LayoutInflater.from(context).inflate(R.layout.oplus_status_bar_mobile_signal_group, (ViewGroup) null);
    }
}
