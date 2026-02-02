package thread_3_teacher_1;
            class PositionEncoder{
                static final double PositionEncoder_0_w_0 = 0.8169233564606688;static final double PositionEncoder_0_w_1 = -0.17226559042903056;static final double PositionEncoder_0_b_0 = -0.7916811334671134;static double RES226_0;
                // Flatten our input matrix as the input
                public static void activate(double PositionEncoder_input_0,double PositionEncoder_input_1){
                    // The compiled expression
                    double RES225_0 = (PositionEncoder_input_0 * PositionEncoder.PositionEncoder_0_w_0)+(PositionEncoder_input_1 * PositionEncoder.PositionEncoder_0_w_1);PositionEncoder.RES226_0 = RES225_0 + PositionEncoder.PositionEncoder_0_b_0;PositionEncoder.RES226_0 = Math.tanh(PositionEncoder.RES226_0);
                };
            }
            