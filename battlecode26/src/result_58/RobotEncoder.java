package result_58;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = 0.8242117355120508;static final double RobotEncoder_0_w_1 = -0.0324619750844477;static final double RobotEncoder_0_w_2 = -0.17017651296779057;static final double RobotEncoder_0_w_3 = -0.6465379625375318;static final double RobotEncoder_0_w_4 = -0.5507651581092863;static final double RobotEncoder_0_w_5 = 0.9134888354001458;static final double RobotEncoder_0_w_6 = -0.8652375076700587;static final double RobotEncoder_0_w_7 = 0.7107556454454724;static final double RobotEncoder_0_b_0 = -0.9292458513301469;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            