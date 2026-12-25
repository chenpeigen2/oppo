package com.coui.appcompat.springchain;

import android.view.View;
import com.coui.appcompat.springchain.api.IChainItem;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIChainItem implements IChainItem {
    public int itemHeight;
    public int itemWidth;
    public int itemX;
    public int itemY;
    private View proxyView;
    public boolean skipSpringChainCalc;

    public COUIChainItem(View view, int i, int i2, int i3, int i4, boolean z) {
        this.proxyView = view;
        this.itemX = i;
        this.itemY = i2;
        this.itemWidth = i3;
        this.itemHeight = i4;
        this.skipSpringChainCalc = z;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemHeight() {
        return this.itemHeight;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemWidth() {
        return this.itemWidth;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemX() {
        return this.itemX;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemY() {
        return this.itemY;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public boolean getSkipSpringChainCalc() {
        return this.skipSpringChainCalc;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemHeight(int i) {
        this.itemHeight = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemWidth(int i) {
        this.itemWidth = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemX(int i) {
        this.itemX = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemY(int i) {
        this.itemY = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setProxyView(View view) {
        this.proxyView = view;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setSkipSpringChainCalc(boolean z) {
        this.skipSpringChainCalc = z;
    }

    public final void updateSpringX(float f) {
        View view = this.proxyView;
        if (view == null) {
            return;
        }
        view.setTranslationX(f);
    }

    public final void updateSpringY(float f) {
        View view = this.proxyView;
        if (view == null) {
            return;
        }
        view.setTranslationY(f);
    }
}
