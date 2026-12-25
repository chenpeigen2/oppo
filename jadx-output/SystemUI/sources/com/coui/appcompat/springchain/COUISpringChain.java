package com.coui.appcompat.springchain;

import com.facebook.rebound.COUISpring;
import com.facebook.rebound.Spring;
import com.facebook.rebound.SpringConfig;
import com.facebook.rebound.SpringConfigRegistry;
import com.facebook.rebound.SpringListener;
import com.facebook.rebound.SpringSystem;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISpringChain implements SpringListener {
    public SpringConfig mAttachmentSpringConfig;
    public int mControlSpringIndex;
    public CopyOnWriteArrayList mListeners;
    public SpringConfig mMainSpringConfig;
    public SpringSystem mSpringSystem;
    public CopyOnWriteArrayList mSprings;
    public static final SpringConfigRegistry registry = SpringConfigRegistry.getInstance();
    public static int id = 0;

    public static COUISpringChain create(SpringSystem springSystem, int i, int i2, int i3, int i4) {
        COUISpringChain cOUISpringChain = new COUISpringChain();
        cOUISpringChain.mListeners = new CopyOnWriteArrayList();
        cOUISpringChain.mSprings = new CopyOnWriteArrayList();
        cOUISpringChain.mControlSpringIndex = -1;
        cOUISpringChain.mSpringSystem = springSystem;
        SpringConfig springConfigFromOrigamiTensionAndFriction = SpringConfig.fromOrigamiTensionAndFriction(i, i2);
        cOUISpringChain.mMainSpringConfig = springConfigFromOrigamiTensionAndFriction;
        SpringConfig springConfigFromOrigamiTensionAndFriction2 = SpringConfig.fromOrigamiTensionAndFriction(i3, i4);
        cOUISpringChain.mAttachmentSpringConfig = springConfigFromOrigamiTensionAndFriction2;
        StringBuilder sb = new StringBuilder("main spring ");
        int i5 = id;
        id = i5 + 1;
        sb.append(i5);
        String string = sb.toString();
        SpringConfigRegistry springConfigRegistry = registry;
        springConfigRegistry.addSpringConfig(springConfigFromOrigamiTensionAndFriction, string);
        StringBuilder sb2 = new StringBuilder("attachment spring ");
        int i6 = id;
        id = i6 + 1;
        sb2.append(i6);
        springConfigRegistry.addSpringConfig(springConfigFromOrigamiTensionAndFriction2, sb2.toString());
        VarHandle.storeStoreFence();
        return cOUISpringChain;
    }

    public final void addSpring(SpringListener springListener) {
        SpringSystem springSystem = this.mSpringSystem;
        COUISpring cOUISpring = new COUISpring(springSystem);
        springSystem.registerSpring(cOUISpring);
        cOUISpring.addListener(this);
        cOUISpring.setSpringConfig(this.mAttachmentSpringConfig).setRestSpeedThreshold(0.1d).setRestDisplacementThreshold(0.1d);
        this.mSprings.add(cOUISpring);
        this.mListeners.add(springListener);
    }

    public List<SpringListener> getAllListeners() {
        return this.mListeners;
    }

    public List<Spring> getAllSprings() {
        return this.mSprings;
    }

    public SpringConfig getAttachmentSpringConfig() {
        return this.mAttachmentSpringConfig;
    }

    public Spring getControlSpring() {
        return (Spring) this.mSprings.get(this.mControlSpringIndex);
    }

    public SpringConfig getMainSpringConfig() {
        return this.mMainSpringConfig;
    }

    @Override // com.facebook.rebound.SpringListener
    public final void onSpringActivate(Spring spring) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int iIndexOf;
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty() || (copyOnWriteArrayList = this.mListeners) == null || copyOnWriteArrayList.isEmpty() || (iIndexOf = this.mSprings.indexOf(spring)) < 0 || iIndexOf >= this.mListeners.size()) {
            return;
        }
        ((SpringListener) this.mListeners.get(iIndexOf)).onSpringActivate(spring);
    }

    @Override // com.facebook.rebound.SpringListener
    public final void onSpringAtRest(Spring spring) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int iIndexOf;
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty() || (copyOnWriteArrayList = this.mListeners) == null || copyOnWriteArrayList.isEmpty() || (iIndexOf = this.mSprings.indexOf(spring)) < 0 || iIndexOf >= this.mListeners.size()) {
            return;
        }
        ((SpringListener) this.mListeners.get(iIndexOf)).onSpringAtRest(spring);
    }

    @Override // com.facebook.rebound.SpringListener
    public final void onSpringEndStateChange(Spring spring) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int iIndexOf;
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty() || (copyOnWriteArrayList = this.mListeners) == null || copyOnWriteArrayList.isEmpty() || (iIndexOf = this.mSprings.indexOf(spring)) < 0 || iIndexOf >= this.mListeners.size()) {
            return;
        }
        ((SpringListener) this.mListeners.get(iIndexOf)).onSpringEndStateChange(spring);
    }

    @Override // com.facebook.rebound.SpringListener
    public final void onSpringUpdate(Spring spring) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int iIndexOf;
        int i;
        int i2;
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty() || (copyOnWriteArrayList = this.mListeners) == null || copyOnWriteArrayList.isEmpty() || (iIndexOf = this.mSprings.indexOf(spring)) < 0 || iIndexOf >= this.mListeners.size()) {
            return;
        }
        SpringListener springListener = (SpringListener) this.mListeners.get(iIndexOf);
        int i3 = this.mControlSpringIndex;
        if (iIndexOf == i3) {
            i2 = iIndexOf - 1;
            i = iIndexOf + 1;
        } else if (iIndexOf < i3) {
            i2 = iIndexOf - 1;
            i = -1;
        } else {
            i = iIndexOf + 1;
            i2 = -1;
        }
        if (i > -1 && i < this.mSprings.size()) {
            ((Spring) this.mSprings.get(i)).setEndValue(spring.getCurrentValue());
        }
        if (i2 > -1 && i2 < this.mSprings.size()) {
            ((Spring) this.mSprings.get(i2)).setEndValue(spring.getCurrentValue());
        }
        springListener.onSpringUpdate(spring);
    }

    public COUISpringChain setControlSpringIndex(int i) {
        this.mControlSpringIndex = i;
        if (((Spring) this.mSprings.get(i)) == null) {
            return null;
        }
        Iterator<Spring> it = this.mSpringSystem.getAllSprings().iterator();
        while (it.hasNext()) {
            it.next().setSpringConfig(this.mAttachmentSpringConfig);
        }
        getControlSpring().setSpringConfig(this.mMainSpringConfig);
        return this;
    }
}
