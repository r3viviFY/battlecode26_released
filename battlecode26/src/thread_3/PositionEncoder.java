package thread_3;
            class PositionEncoder{
                static final double PositionEncoder_0_w_0 = -0.90822747581075;static final double PositionEncoder_0_w_1 = 0.15731580823501343;static final double PositionEncoder_0_b_0 = -0.1110576279889633;static double RES226_0;
                // Flatten our input matrix as the input
                public static void activate(double PositionEncoder_input_0,double PositionEncoder_input_1){
                    // The compiled expression
                    double RES225_0 = (PositionEncoder_input_0 * PositionEncoder.PositionEncoder_0_w_0)+(PositionEncoder_input_1 * PositionEncoder.PositionEncoder_0_w_1);PositionEncoder.RES226_0 = RES225_0 + PositionEncoder.PositionEncoder_0_b_0;PositionEncoder.RES226_0 = Math.tanh(PositionEncoder.RES226_0);
                };
            }
            