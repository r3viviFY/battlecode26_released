package thread_5_teacher_2;
            class PositionEncoder{
                static final double PositionEncoder_0_w_0 = -1.0354854325237492;static final double PositionEncoder_0_w_1 = -0.34506045206106545;static final double PositionEncoder_0_b_0 = 0.01743967480198989;static double RES226_0;
                // Flatten our input matrix as the input
                public static void activate(double PositionEncoder_input_0,double PositionEncoder_input_1){
                    // The compiled expression
                    double RES225_0 = (PositionEncoder_input_0 * PositionEncoder.PositionEncoder_0_w_0)+(PositionEncoder_input_1 * PositionEncoder.PositionEncoder_0_w_1);PositionEncoder.RES226_0 = RES225_0 + PositionEncoder.PositionEncoder_0_b_0;PositionEncoder.RES226_0 = Math.tanh(PositionEncoder.RES226_0);
                };
            }
            