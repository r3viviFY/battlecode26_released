package thread_2;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = -0.2546533362955299;static final double RobotEncoder_0_w_1 = -0.05944206979241917;static final double RobotEncoder_0_w_2 = -0.07654492446314953;static final double RobotEncoder_0_w_3 = -0.7920009896324065;static final double RobotEncoder_0_w_4 = -0.5999945703691993;static final double RobotEncoder_0_w_5 = 0.08842078129824005;static final double RobotEncoder_0_w_6 = -0.6685093473200425;static final double RobotEncoder_0_w_7 = -0.6248925763765694;static final double RobotEncoder_0_b_0 = 0.5355511549772518;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            