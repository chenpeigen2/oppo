package com.coui.appcompat.seekbar;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUISeekBar$setOnSeekBarChangeListener$1$1 implements COUISeekBarCore.OnSeekBarChangeListener {
    public /* synthetic */ COUISeekBar.OnSeekBarChangeListener $l;

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
    public void onProgressChanged(COUISeekBarCore cOUISeekBarCore, int i, boolean z) {
        this.$l.onProgressChanged((COUISeekBar) cOUISeekBarCore, i, z);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
    public void onStartTrackingTouch(COUISeekBarCore cOUISeekBarCore) {
        this.$l.onStartTrackingTouch((COUISeekBar) cOUISeekBarCore);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
    public void onStopTrackingTouch(COUISeekBarCore cOUISeekBarCore) {
        this.$l.onStopTrackingTouch((COUISeekBar) cOUISeekBarCore);
    }
}
