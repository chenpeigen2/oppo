package com.coui.appcompat.springchain.api;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IChainItem {
    int getItemHeight();

    int getItemWidth();

    int getItemX();

    int getItemY();

    boolean getSkipSpringChainCalc();

    void setItemHeight(int i);

    void setItemWidth(int i);

    void setItemX(int i);

    void setItemY(int i);

    void setProxyView(View view);

    void setSkipSpringChainCalc(boolean z);
}
