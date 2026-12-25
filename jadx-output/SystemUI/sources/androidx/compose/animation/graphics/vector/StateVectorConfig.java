package androidx.compose.animation.graphics.vector;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.VectorConfig;
import androidx.compose.ui.graphics.vector.VectorProperty;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateVectorConfig implements VectorConfig {
    private State fillAlphaState;
    private State fillColorState;
    private State pathDataState;
    private State pivotXState;
    private State pivotYState;
    private State rotationState;
    private State scaleXState;
    private State scaleYState;
    private State strokeAlphaState;
    private State strokeColorState;
    private State strokeWidthState;
    private State translateXState;
    private State translateYState;
    private State trimPathEndState;
    private State trimPathOffsetState;
    private State trimPathStartState;

    public final State getFillAlphaState() {
        return this.fillAlphaState;
    }

    public final State getFillColorState() {
        return this.fillColorState;
    }

    @Override // androidx.compose.ui.graphics.vector.VectorConfig
    public <T> T getOrDefault(VectorProperty vectorProperty, T t) {
        T t2;
        if (vectorProperty instanceof VectorProperty.Rotation) {
            State state = this.rotationState;
            if (state != null) {
                return (T) Float.valueOf(((Number) state.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.PivotX) {
            State state2 = this.pivotXState;
            if (state2 != null) {
                return (T) Float.valueOf(((Number) state2.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.PivotY) {
            State state3 = this.pivotYState;
            if (state3 != null) {
                return (T) Float.valueOf(((Number) state3.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.ScaleX) {
            State state4 = this.scaleXState;
            if (state4 != null) {
                return (T) Float.valueOf(((Number) state4.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.ScaleY) {
            State state5 = this.scaleYState;
            if (state5 != null) {
                return (T) Float.valueOf(((Number) state5.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.TranslateX) {
            State state6 = this.translateXState;
            if (state6 != null) {
                return (T) Float.valueOf(((Number) state6.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.TranslateY) {
            State state7 = this.translateYState;
            if (state7 != null) {
                return (T) Float.valueOf(((Number) state7.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.PathData) {
            State state8 = this.pathDataState;
            if (state8 != null && (t2 = (T) ((List) state8.getValue())) != null) {
                return t2;
            }
        } else if (vectorProperty instanceof VectorProperty.Fill) {
            State state9 = this.fillColorState;
            if (state9 != null) {
                return (T) new SolidColor(((Color) state9.getValue()).value);
            }
        } else if (vectorProperty instanceof VectorProperty.FillAlpha) {
            State state10 = this.fillAlphaState;
            if (state10 != null) {
                return (T) Float.valueOf(((Number) state10.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.Stroke) {
            State state11 = this.strokeColorState;
            if (state11 != null) {
                return (T) new SolidColor(((Color) state11.getValue()).value);
            }
        } else if (vectorProperty instanceof VectorProperty.StrokeLineWidth) {
            State state12 = this.strokeWidthState;
            if (state12 != null) {
                return (T) Float.valueOf(((Number) state12.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.StrokeAlpha) {
            State state13 = this.strokeAlphaState;
            if (state13 != null) {
                return (T) Float.valueOf(((Number) state13.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.TrimPathStart) {
            State state14 = this.trimPathStartState;
            if (state14 != null) {
                return (T) Float.valueOf(((Number) state14.getValue()).floatValue());
            }
        } else if (vectorProperty instanceof VectorProperty.TrimPathEnd) {
            State state15 = this.trimPathEndState;
            if (state15 != null) {
                return (T) Float.valueOf(((Number) state15.getValue()).floatValue());
            }
        } else {
            if (!(vectorProperty instanceof VectorProperty.TrimPathOffset)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            State state16 = this.trimPathOffsetState;
            if (state16 != null) {
                return (T) Float.valueOf(((Number) state16.getValue()).floatValue());
            }
        }
        return t;
    }

    public final State getPathDataState() {
        return this.pathDataState;
    }

    public final State getPivotXState() {
        return this.pivotXState;
    }

    public final State getPivotYState() {
        return this.pivotYState;
    }

    public final State getRotationState() {
        return this.rotationState;
    }

    public final State getScaleXState() {
        return this.scaleXState;
    }

    public final State getScaleYState() {
        return this.scaleYState;
    }

    public final State getStrokeAlphaState() {
        return this.strokeAlphaState;
    }

    public final State getStrokeColorState() {
        return this.strokeColorState;
    }

    public final State getStrokeWidthState() {
        return this.strokeWidthState;
    }

    public final State getTranslateXState() {
        return this.translateXState;
    }

    public final State getTranslateYState() {
        return this.translateYState;
    }

    public final State getTrimPathEndState() {
        return this.trimPathEndState;
    }

    public final State getTrimPathOffsetState() {
        return this.trimPathOffsetState;
    }

    public final State getTrimPathStartState() {
        return this.trimPathStartState;
    }

    public final void merge(StateVectorConfig stateVectorConfig) {
        State state = stateVectorConfig.rotationState;
        if (state != null) {
            this.rotationState = state;
        }
        State state2 = stateVectorConfig.pivotXState;
        if (state2 != null) {
            this.pivotXState = state2;
        }
        State state3 = stateVectorConfig.pivotYState;
        if (state3 != null) {
            this.pivotYState = state3;
        }
        State state4 = stateVectorConfig.scaleXState;
        if (state4 != null) {
            this.scaleXState = state4;
        }
        State state5 = stateVectorConfig.scaleYState;
        if (state5 != null) {
            this.scaleYState = state5;
        }
        State state6 = stateVectorConfig.translateXState;
        if (state6 != null) {
            this.translateXState = state6;
        }
        State state7 = stateVectorConfig.translateYState;
        if (state7 != null) {
            this.translateYState = state7;
        }
        State state8 = stateVectorConfig.pathDataState;
        if (state8 != null) {
            this.pathDataState = state8;
        }
        State state9 = stateVectorConfig.fillColorState;
        if (state9 != null) {
            this.fillColorState = state9;
        }
        State state10 = stateVectorConfig.strokeColorState;
        if (state10 != null) {
            this.strokeColorState = state10;
        }
        State state11 = stateVectorConfig.strokeWidthState;
        if (state11 != null) {
            this.strokeWidthState = state11;
        }
        State state12 = stateVectorConfig.strokeAlphaState;
        if (state12 != null) {
            this.strokeAlphaState = state12;
        }
        State state13 = stateVectorConfig.fillAlphaState;
        if (state13 != null) {
            this.fillAlphaState = state13;
        }
        State state14 = stateVectorConfig.trimPathStartState;
        if (state14 != null) {
            this.trimPathStartState = state14;
        }
        State state15 = stateVectorConfig.trimPathEndState;
        if (state15 != null) {
            this.trimPathEndState = state15;
        }
        State state16 = stateVectorConfig.trimPathOffsetState;
        if (state16 != null) {
            this.trimPathOffsetState = state16;
        }
    }

    public final void setFillAlphaState(State state) {
        this.fillAlphaState = state;
    }

    public final void setFillColorState(State state) {
        this.fillColorState = state;
    }

    public final void setPathDataState(State state) {
        this.pathDataState = state;
    }

    public final void setPivotXState(State state) {
        this.pivotXState = state;
    }

    public final void setPivotYState(State state) {
        this.pivotYState = state;
    }

    public final void setRotationState(State state) {
        this.rotationState = state;
    }

    public final void setScaleXState(State state) {
        this.scaleXState = state;
    }

    public final void setScaleYState(State state) {
        this.scaleYState = state;
    }

    public final void setStrokeAlphaState(State state) {
        this.strokeAlphaState = state;
    }

    public final void setStrokeColorState(State state) {
        this.strokeColorState = state;
    }

    public final void setStrokeWidthState(State state) {
        this.strokeWidthState = state;
    }

    public final void setTranslateXState(State state) {
        this.translateXState = state;
    }

    public final void setTranslateYState(State state) {
        this.translateYState = state;
    }

    public final void setTrimPathEndState(State state) {
        this.trimPathEndState = state;
    }

    public final void setTrimPathOffsetState(State state) {
        this.trimPathOffsetState = state;
    }

    public final void setTrimPathStartState(State state) {
        this.trimPathStartState = state;
    }
}
