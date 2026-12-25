package com.android.systemui.navigationbar.views.buttons;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContextualButtonGroup extends ButtonDispatcher {
    public final List mButtonData;
    public boolean mHideWhenNoContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ButtonData {
        public ContextualButton button;
        public boolean markedVisible;

        public void setVisibility(int i) {
            this.button.setVisibility(i);
        }
    }

    public ContextualButtonGroup() {
        super(R.id.menu_container);
        this.mButtonData = new ArrayList();
        this.mHideWhenNoContent = false;
        super.setVisibility(4);
    }

    public ContextualButton getVisibleContextButton() {
        for (int size = ((ArrayList) this.mButtonData).size() - 1; size >= 0; size--) {
            if (((ButtonData) ((ArrayList) this.mButtonData).get(size)).markedVisible) {
                return ((ButtonData) ((ArrayList) this.mButtonData).get(size)).button;
            }
        }
        return null;
    }

    public final void setButtonVisibility(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 >= ((ArrayList) this.mButtonData).size()) {
                i2 = -1;
                break;
            } else if (((ButtonData) ((ArrayList) this.mButtonData).get(i2)).button.getId() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            a$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Cannot find the button id of ", " in context group"));
            return;
        }
        setVisibility(4);
        ((ButtonData) ((ArrayList) this.mButtonData).get(i2)).markedVisible = z;
        int size = ((ArrayList) this.mButtonData).size() - 1;
        boolean z2 = false;
        while (true) {
            List list = this.mButtonData;
            if (size < 0) {
                ((ButtonData) ((ArrayList) list).get(i2)).button.getVisibility();
                return;
            }
            ButtonData buttonData = (ButtonData) ((ArrayList) list).get(size);
            if (z2 || !buttonData.markedVisible) {
                buttonData.setVisibility(4);
            } else {
                buttonData.setVisibility(0);
                setVisibility(0);
                z2 = true;
            }
            size--;
        }
    }

    public void setHideWhenNoContent(boolean z) {
        this.mHideWhenNoContent = z;
        setVisibilityToParent(z);
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonDispatcher
    public void setVisibility(int i) {
        if (this.mHideWhenNoContent) {
            i = i == 0 ? 0 : 8;
        }
        super.setVisibility(i);
    }

    public final void updateIcons(int i, int i2) {
        Iterator it = this.mButtonData.iterator();
        while (it.hasNext()) {
            ContextualButton contextualButton = ((ButtonData) it.next()).button;
            if (contextualButton.mIconResId != 0) {
                KeyButtonDrawable imageDrawable = contextualButton.getImageDrawable();
                KeyButtonDrawable newDrawable = contextualButton.getNewDrawable(i, i2);
                if (imageDrawable != null) {
                    newDrawable.setDarkIntensity(imageDrawable.getDarkIntensity());
                }
                contextualButton.setImageDrawable(newDrawable);
            }
        }
    }
}
