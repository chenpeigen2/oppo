package com.android.systemui.ambient.statusbar.ui;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.PrivacyType;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda9 implements PrivacyItemController.Callback {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged(List list) throws Resources.NotFoundException {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        final int i = 0;
        ambientStatusBarViewController.showIcon(7, R.string.location_active_dream_overlay_content_description, list.stream().anyMatch(new Predicate() { // from class: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                PrivacyItem privacyItem = (PrivacyItem) obj;
                switch (i) {
                    case 0:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_LOCATION) {
                            break;
                        }
                        break;
                    case 1:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_MICROPHONE) {
                            break;
                        }
                        break;
                    default:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_CAMERA) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }));
        final int i2 = 1;
        ambientStatusBarViewController.showIcon(8, R.string.mic_privacy_dream_overlay_content_description, list.stream().anyMatch(new Predicate() { // from class: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                PrivacyItem privacyItem = (PrivacyItem) obj;
                switch (i2) {
                    case 0:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_LOCATION) {
                            break;
                        }
                        break;
                    case 1:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_MICROPHONE) {
                            break;
                        }
                        break;
                    default:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_CAMERA) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }));
        final int i3 = 2;
        ambientStatusBarViewController.showIcon(9, R.string.camera_privacy_dream_overlay_content_description, list.stream().anyMatch(new Predicate() { // from class: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                PrivacyItem privacyItem = (PrivacyItem) obj;
                switch (i3) {
                    case 0:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_LOCATION) {
                            break;
                        }
                        break;
                    case 1:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_MICROPHONE) {
                            break;
                        }
                        break;
                    default:
                        if (privacyItem.getPrivacyType() == PrivacyType.TYPE_CAMERA) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }));
    }
}
